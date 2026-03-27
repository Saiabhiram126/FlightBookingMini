package com.example.flightbooking.service;

import com.example.flightbooking.dto.BookingDTO;
import com.example.flightbooking.dto.CreateBookingRequest;
import com.example.flightbooking.dto.PageResponseDTO;
import com.example.flightbooking.entity.Booking;
import com.example.flightbooking.entity.Flight;
import com.example.flightbooking.entity.Passenger;
import com.example.flightbooking.exception.InvalidBookingException;
import com.example.flightbooking.exception.ResourceNotFoundException;
import com.example.flightbooking.mapper.BookingMapper;
import com.example.flightbooking.repository.BookingRepository;
import com.example.flightbooking.repository.FlightRepository;
import com.example.flightbooking.repository.PassengerRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Slf4j
@Service
@Transactional
public class BookingService {

    private final BookingRepository bookingRepository;
    private final FlightRepository flightRepository;
    private final PassengerRepository passengerRepository;
    private final BookingMapper bookingMapper;

    public BookingService(BookingRepository bookingRepository, FlightRepository flightRepository,
                         PassengerRepository passengerRepository, BookingMapper bookingMapper) {
        this.bookingRepository = bookingRepository;
        this.flightRepository = flightRepository;
        this.passengerRepository = passengerRepository;
        this.bookingMapper = bookingMapper;
    }

    public BookingDTO createBooking(CreateBookingRequest request) {
        log.info("Creating new booking for passenger ID: {} on flight ID: {}", 
                 request.getPassengerId(), request.getFlightId());

        Passenger passenger = passengerRepository.findById(request.getPassengerId())
                .orElseThrow(() -> new ResourceNotFoundException("Passenger not found with ID: " + request.getPassengerId()));

        Flight flight = flightRepository.findById(request.getFlightId())
                .orElseThrow(() -> new ResourceNotFoundException("Flight not found with ID: " + request.getFlightId()));

        // Validate booking can be made
        if (!flight.isAvailable()) {
            throw new InvalidBookingException("Flight is not available for booking");
        }

        if (flight.getAvailableSeats() < request.getNumberOfSeats()) {
            throw new InvalidBookingException("Not enough available seats. Available: " + flight.getAvailableSeats() 
                    + ", Requested: " + request.getNumberOfSeats());
        }

        // Calculate total price
        BigDecimal totalPrice = flight.getPricePerSeat()
                .multiply(BigDecimal.valueOf(request.getNumberOfSeats()));

        // Create booking
        Booking booking = Booking.builder()
                .bookingReference(generateBookingReference())
                .passenger(passenger)
                .flight(flight)
                .numberOfSeats(request.getNumberOfSeats())
                .totalPrice(totalPrice)
                .status(Booking.BookingStatus.PENDING)
                .specialRequests(request.getSpecialRequests())
                .build();

        // Update flight availability
        flight.decreaseAvailableSeats(request.getNumberOfSeats());
        flightRepository.save(flight);

        Booking savedBooking = bookingRepository.save(booking);
        log.info("Booking created successfully with reference: {}", savedBooking.getBookingReference());
        return bookingMapper.toDTO(savedBooking);
    }

    @Transactional(readOnly = true)
    public BookingDTO getBookingById(Long id) {
        log.debug("Fetching booking with ID: {}", id);
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Booking not found with ID: " + id));
        return bookingMapper.toDTO(booking);
    }

    @Transactional(readOnly = true)
    public BookingDTO getBookingByReference(String reference) {
        log.debug("Fetching booking with reference: {}", reference);
        Booking booking = bookingRepository.findByBookingReference(reference)
                .orElseThrow(() -> new ResourceNotFoundException("Booking not found with reference: " + reference));
        return bookingMapper.toDTO(booking);
    }

    @Transactional(readOnly = true)
    public PageResponseDTO<BookingDTO> getAllBookings(int page, int size) {
        log.debug("Fetching all bookings - page: {}, size: {}", page, size);
        Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").descending());
        Page<Booking> bookings = bookingRepository.findAll(pageable);
        return mapToPageResponse(bookings);
    }

    @Transactional(readOnly = true)
    public PageResponseDTO<BookingDTO> getPassengerBookings(Long passengerId, int page, int size) {
        log.info("Fetching bookings for passenger ID: {}", passengerId);
        Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").descending());
        Page<Booking> bookings = bookingRepository.findByPassengerId(passengerId, pageable);
        return mapToPageResponse(bookings);
    }

    @Transactional(readOnly = true)
    public PageResponseDTO<BookingDTO> getFlightBookings(Long flightId, int page, int size) {
        log.info("Fetching bookings for flight ID: {}", flightId);
        Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").descending());
        Page<Booking> bookings = bookingRepository.findByFlightId(flightId, pageable);
        return mapToPageResponse(bookings);
    }

    @Transactional(readOnly = true)
    public PageResponseDTO<BookingDTO> getBookingsByDateRange(LocalDateTime startDate, LocalDateTime endDate, 
                                                              int page, int size) {
        log.info("Fetching bookings between {} and {}", startDate, endDate);
        Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").descending());
        Page<Booking> bookings = bookingRepository.findByCreatedDateRange(startDate, endDate, pageable);
        return mapToPageResponse(bookings);
    }

    public BookingDTO confirmBooking(Long id) {
        log.info("Confirming booking with ID: {}", id);
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Booking not found with ID: " + id));

        if (booking.getStatus() != Booking.BookingStatus.PENDING) {
            throw new InvalidBookingException("Only PENDING bookings can be confirmed");
        }

        booking.setStatus(Booking.BookingStatus.CONFIRMED);
        Booking updatedBooking = bookingRepository.save(booking);
        log.info("Booking confirmed successfully");
        return bookingMapper.toDTO(updatedBooking);
    }

    public BookingDTO cancelBooking(Long id) {
        log.info("Cancelling booking with ID: {}", id);
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Booking not found with ID: " + id));

        if (!booking.canBeCancelled()) {
            throw new InvalidBookingException("Booking cannot be cancelled in " + booking.getStatus() + " status");
        }

        booking.cancel();

        // Refund seats to flight
        Flight flight = booking.getFlight();
        flight.increaseAvailableSeats(booking.getNumberOfSeats());
        flightRepository.save(flight);

        Booking updatedBooking = bookingRepository.save(booking);
        log.info("Booking cancelled successfully");
        return bookingMapper.toDTO(updatedBooking);
    }

    public void deleteBooking(Long id) {
        log.info("Deleting booking with ID: {}", id);
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Booking not found with ID: " + id));
        bookingRepository.delete(booking);
        log.info("Booking deleted successfully");
    }

    @Transactional(readOnly = true)
    public Integer getFlightBookingCount(Long flightId) {
        return bookingRepository.countActiveBookingsByFlightId(flightId);
    }

    private String generateBookingReference() {
        return "BK" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }

    private PageResponseDTO<BookingDTO> mapToPageResponse(Page<Booking> page) {
        return PageResponseDTO.<BookingDTO>builder()
                .content(bookingMapper.toDTOList(page.getContent()))
                .pageNumber(page.getNumber())
                .pageSize(page.getSize())
                .totalElements(page.getTotalElements())
                .totalPages(page.getTotalPages())
                .isFirst(page.isFirst())
                .isLast(page.isLast())
                .hasPrevious(page.hasPrevious())
                .hasNext(page.hasNext())
                .build();
    }
}
