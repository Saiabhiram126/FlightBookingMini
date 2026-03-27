package com.example.flightbooking.service;

import com.example.flightbooking.dto.CreateFlightRequest;
import com.example.flightbooking.dto.FlightDTO;
import com.example.flightbooking.dto.PageResponseDTO;
import com.example.flightbooking.entity.Flight;
import com.example.flightbooking.exception.ResourceNotFoundException;
import com.example.flightbooking.mapper.FlightMapper;
import com.example.flightbooking.repository.FlightRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Slf4j
@Service
@Transactional
public class FlightService {

    private final FlightRepository flightRepository;
    private final FlightMapper flightMapper;

    public FlightService(FlightRepository flightRepository, FlightMapper flightMapper) {
        this.flightRepository = flightRepository;
        this.flightMapper = flightMapper;
    }

    public FlightDTO createFlight(CreateFlightRequest request) {
        log.info("Creating new flight: {}", request.getFlightNumber());

        Flight flight = Flight.builder()
                .flightNumber(request.getFlightNumber())
                .airline(request.getAirline())
                .departureCity(request.getDepartureCity())
                .arrivalCity(request.getArrivalCity())
                .totalSeats(request.getTotalSeats())
                .availableSeats(request.getTotalSeats())
                .pricePerSeat(request.getPricePerSeat())
                .departureTime(request.getDepartureTime())
                .arrivalTime(request.getArrivalTime())
                .status(Flight.FlightStatus.SCHEDULED)
                .build();

        Flight savedFlight = flightRepository.save(flight);
        log.info("Flight created successfully with ID: {}", savedFlight.getId());
        return flightMapper.toDTO(savedFlight);
    }

    @Transactional(readOnly = true)
    public FlightDTO getFlightById(Long id) {
        log.debug("Fetching flight with ID: {}", id);
        Flight flight = flightRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Flight not found with ID: " + id));
        return flightMapper.toDTO(flight);
    }

    @Transactional(readOnly = true)
    public FlightDTO getFlightByNumber(String flightNumber) {
        log.debug("Fetching flight with number: {}", flightNumber);
        Flight flight = flightRepository.findByFlightNumber(flightNumber)
                .orElseThrow(() -> new ResourceNotFoundException("Flight not found with number: " + flightNumber));
        return flightMapper.toDTO(flight);
    }

    @Transactional(readOnly = true)
    public PageResponseDTO<FlightDTO> getAllFlights(int page, int size) {
        log.debug("Fetching all flights with pagination - page: {}, size: {}", page, size);
        Pageable pageable = PageRequest.of(page, size, Sort.by("departureTime").ascending());
        Page<Flight> flights = flightRepository.findAll(pageable);
        return mapToPageResponse(flights);
    }

    @Transactional(readOnly = true)
    public PageResponseDTO<FlightDTO> getAvailableFlights(int page, int size) {
        log.debug("Fetching available flights");
        Pageable pageable = PageRequest.of(page, size, Sort.by("departureTime").ascending());
        Page<Flight> flights = flightRepository.findAllAvailableFlights(pageable);
        return mapToPageResponse(flights);
    }

    @Transactional(readOnly = true)
    public PageResponseDTO<FlightDTO> searchFlights(String departureCity, String arrivalCity, int page, int size) {
        log.info("Searching flights from {} to {}", departureCity, arrivalCity);
        Pageable pageable = PageRequest.of(page, size, Sort.by("departureTime").ascending());
        Page<Flight> flights = flightRepository.findByDepartureCityAndArrivalCity(
                departureCity, arrivalCity, pageable);
        return mapToPageResponse(flights);
    }

    @Transactional(readOnly = true)
    public List<FlightDTO> getFlightsByAirline(String airline) {
        log.debug("Fetching flights for airline: {}", airline);
        List<Flight> flights = flightRepository.findByAirline(airline);
        return flightMapper.toDTOList(flights);
    }

    @Transactional(readOnly = true)
    public List<FlightDTO> getFlightsByDateRange(LocalDateTime startDate, LocalDateTime endDate) {
        log.debug("Fetching flights between {} and {}", startDate, endDate);
        List<Flight> flights = flightRepository.findByDepartureDateRange(startDate, endDate);
        return flightMapper.toDTOList(flights);
    }

    public FlightDTO updateFlight(Long id, FlightDTO flightDTO) {
        log.info("Updating flight with ID: {}", id);
        Flight flight = flightRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Flight not found with ID: " + id));

        flight.setAirline(flightDTO.getAirline());
        flight.setDepartureCity(flightDTO.getDepartureCity());
        flight.setArrivalCity(flightDTO.getArrivalCity());
        flight.setPricePerSeat(flightDTO.getPricePerSeat());
        flight.setDepartureTime(flightDTO.getDepartureTime());
        flight.setArrivalTime(flightDTO.getArrivalTime());

        Flight updatedFlight = flightRepository.save(flight);
        log.info("Flight updated successfully");
        return flightMapper.toDTO(updatedFlight);
    }

    public void deleteFlight(Long id) {
        log.info("Deleting flight with ID: {}", id);
        Flight flight = flightRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Flight not found with ID: " + id));
        flightRepository.delete(flight);
        log.info("Flight deleted successfully");
    }

    public void updateFlightStatus(Long id, Flight.FlightStatus status) {
        log.info("Updating flight status for ID: {} to {}", id, status);
        Flight flight = flightRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Flight not found with ID: " + id));
        flight.setStatus(status);
        flightRepository.save(flight);
    }

    private PageResponseDTO<FlightDTO> mapToPageResponse(Page<Flight> page) {
        return PageResponseDTO.<FlightDTO>builder()
                .content(flightMapper.toDTOList(page.getContent()))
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
