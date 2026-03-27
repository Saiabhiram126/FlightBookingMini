package com.example.flightbooking.controller;

import com.example.flightbooking.dto.BookingDTO;
import com.example.flightbooking.dto.CreateBookingRequest;
import com.example.flightbooking.dto.PageResponseDTO;
import com.example.flightbooking.service.BookingService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@Slf4j
@RestController
@RequestMapping("/api/v1/bookings")
@Tag(name = "Booking Management", description = "APIs for managing flight bookings")
public class BookingController {

    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @PostMapping
    @Operation(summary = "Create a new booking", description = "Creates a new flight booking")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Booking created successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid input or unavailable seats"),
            @ApiResponse(responseCode = "404", description = "Passenger or flight not found")
    })
    public ResponseEntity<BookingDTO> createBooking(@Valid @RequestBody CreateBookingRequest request) {
        log.info("CREATE - New booking for passenger: {}", request.getPassengerId());
        BookingDTO booking = bookingService.createBooking(request);
        return new ResponseEntity<>(booking, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get booking by ID", description = "Retrieves a specific booking by its ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Booking found"),
            @ApiResponse(responseCode = "404", description = "Booking not found")
    })
    public ResponseEntity<BookingDTO> getBookingById(
            @Parameter(description = "Booking ID", required = true) @PathVariable Long id) {
        log.info("READ - Get booking: {}", id);
        BookingDTO booking = bookingService.getBookingById(id);
        return ResponseEntity.ok(booking);
    }

    @GetMapping("/reference/{reference}")
    @Operation(summary = "Get booking by reference", description = "Retrieves a booking by its reference number")
    public ResponseEntity<BookingDTO> getBookingByReference(
            @Parameter(description = "Booking reference", required = true) @PathVariable String reference) {
        log.info("READ - Get booking by reference: {}", reference);
        BookingDTO booking = bookingService.getBookingByReference(reference);
        return ResponseEntity.ok(booking);
    }

    @GetMapping
    @Operation(summary = "Get all bookings", description = "Retrieves all bookings with pagination")
    public ResponseEntity<PageResponseDTO<BookingDTO>> getAllBookings(
            @Parameter(description = "Page number (0-indexed)") @RequestParam(defaultValue = "0") int page,
            @Parameter(description = "Page size") @RequestParam(defaultValue = "20") int size) {
        log.info("READ - Get all bookings, page: {}, size: {}", page, size);
        PageResponseDTO<BookingDTO> bookings = bookingService.getAllBookings(page, size);
        return ResponseEntity.ok(bookings);
    }

    @GetMapping("/passenger/{passengerId}")
    @Operation(summary = "Get bookings by passenger", description = "Retrieves all bookings for a specific passenger")
    public ResponseEntity<PageResponseDTO<BookingDTO>> getPassengerBookings(
            @Parameter(description = "Passenger ID", required = true) @PathVariable Long passengerId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        log.info("READ - Get bookings for passenger: {}", passengerId);
        PageResponseDTO<BookingDTO> bookings = bookingService.getPassengerBookings(passengerId, page, size);
        return ResponseEntity.ok(bookings);
    }

    @GetMapping("/flight/{flightId}")
    @Operation(summary = "Get bookings by flight", description = "Retrieves all bookings for a specific flight")
    public ResponseEntity<PageResponseDTO<BookingDTO>> getFlightBookings(
            @Parameter(description = "Flight ID", required = true) @PathVariable Long flightId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        log.info("READ - Get bookings for flight: {}", flightId);
        PageResponseDTO<BookingDTO> bookings = bookingService.getFlightBookings(flightId, page, size);
        return ResponseEntity.ok(bookings);
    }

    @GetMapping("/date-range")
    @Operation(summary = "Get bookings by date range", description = "Retrieves bookings within a date range")
    public ResponseEntity<PageResponseDTO<BookingDTO>> getBookingsByDateRange(
            @Parameter(description = "Start date (ISO format)") @RequestParam
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startDate,
            @Parameter(description = "End date (ISO format)") @RequestParam
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime endDate,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        log.info("READ - Get bookings between {} and {}", startDate, endDate);
        PageResponseDTO<BookingDTO> bookings = bookingService.getBookingsByDateRange(startDate, endDate, page, size);
        return ResponseEntity.ok(bookings);
    }

    @PostMapping("/{id}/confirm")
    @Operation(summary = "Confirm a booking", description = "Confirms a pending booking")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Booking confirmed"),
            @ApiResponse(responseCode = "404", description = "Booking not found"),
            @ApiResponse(responseCode = "400", description = "Booking cannot be confirmed")
    })
    public ResponseEntity<BookingDTO> confirmBooking(
            @Parameter(description = "Booking ID", required = true) @PathVariable Long id) {
        log.info("UPDATE - Confirm booking: {}", id);
        BookingDTO booking = bookingService.confirmBooking(id);
        return ResponseEntity.ok(booking);
    }

    @PostMapping("/{id}/cancel")
    @Operation(summary = "Cancel a booking", description = "Cancels an existing booking and refunds seats")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Booking cancelled"),
            @ApiResponse(responseCode = "404", description = "Booking not found"),
            @ApiResponse(responseCode = "400", description = "Booking cannot be cancelled")
    })
    public ResponseEntity<BookingDTO> cancelBooking(
            @Parameter(description = "Booking ID", required = true) @PathVariable Long id) {
        log.info("UPDATE - Cancel booking: {}", id);
        BookingDTO booking = bookingService.cancelBooking(id);
        return ResponseEntity.ok(booking);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a booking", description = "Deletes a booking from the system")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Booking deleted"),
            @ApiResponse(responseCode = "404", description = "Booking not found")
    })
    public ResponseEntity<Void> deleteBooking(
            @Parameter(description = "Booking ID", required = true) @PathVariable Long id) {
        log.info("DELETE - Booking: {}", id);
        bookingService.deleteBooking(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/flight/{flightId}/count")
    @Operation(summary = "Get booking count for flight", description = "Returns the number of active bookings for a flight")
    public ResponseEntity<Integer> getFlightBookingCount(
            @Parameter(description = "Flight ID", required = true) @PathVariable Long flightId) {
        log.info("READ - Get booking count for flight: {}", flightId);
        Integer count = bookingService.getFlightBookingCount(flightId);
        return ResponseEntity.ok(count);
    }
}
