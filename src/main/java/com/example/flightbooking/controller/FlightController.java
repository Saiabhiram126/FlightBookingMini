package com.example.flightbooking.controller;

import com.example.flightbooking.dto.CreateFlightRequest;
import com.example.flightbooking.dto.FlightDTO;
import com.example.flightbooking.dto.PageResponseDTO;
import com.example.flightbooking.entity.Flight;
import com.example.flightbooking.service.FlightService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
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
import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api/v1/flights")
@Tag(name = "Flight Management", description = "APIs for managing flights")
public class FlightController {

    private final FlightService flightService;

    public FlightController(FlightService flightService) {
        this.flightService = flightService;
    }

    @PostMapping
    @Operation(summary = "Create a new flight", description = "Creates a new flight in the system")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Flight created successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid input")
    })
    public ResponseEntity<FlightDTO> createFlight(@Valid @RequestBody CreateFlightRequest request) {
        log.info("CREATE - New flight request: {}", request.getFlightNumber());
        FlightDTO flight = flightService.createFlight(request);
        return new ResponseEntity<>(flight, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get flight by ID", description = "Retrieves a specific flight by its ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Flight found"),
            @ApiResponse(responseCode = "404", description = "Flight not found")
    })
    public ResponseEntity<FlightDTO> getFlightById(
            @Parameter(description = "Flight ID", required = true) @PathVariable Long id) {
        log.info("READ - Get flight: {}", id);
        FlightDTO flight = flightService.getFlightById(id);
        return ResponseEntity.ok(flight);
    }

    @GetMapping("/number/{flightNumber}")
    @Operation(summary = "Get flight by flight number", description = "Retrieves a specific flight by its flight number")
    public ResponseEntity<FlightDTO> getFlightByNumber(
            @Parameter(description = "Flight number", required = true) @PathVariable String flightNumber) {
        log.info("READ - Get flight by number: {}", flightNumber);
        FlightDTO flight = flightService.getFlightByNumber(flightNumber);
        return ResponseEntity.ok(flight);
    }

    @GetMapping
    @Operation(summary = "Get all flights with pagination", description = "Retrieves all flights with pagination support")
    @ApiResponse(responseCode = "200", description = "List of flights")
    public ResponseEntity<PageResponseDTO<FlightDTO>> getAllFlights(
            @Parameter(description = "Page number (0-indexed)", example = "0")
            @RequestParam(defaultValue = "0") int page,
            @Parameter(description = "Page size", example = "20")
            @RequestParam(defaultValue = "20") int size) {
        log.info("READ - Get all flights, page: {}, size: {}", page, size);
        PageResponseDTO<FlightDTO> flights = flightService.getAllFlights(page, size);
        return ResponseEntity.ok(flights);
    }

    @GetMapping("/available")
    @Operation(summary = "Get available flights", description = "Retrieves all flights with available seats")
    public ResponseEntity<PageResponseDTO<FlightDTO>> getAvailableFlights(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        log.info("READ - Get available flights");
        PageResponseDTO<FlightDTO> flights = flightService.getAvailableFlights(page, size);
        return ResponseEntity.ok(flights);
    }

    @GetMapping("/search")
    @Operation(summary = "Search flights", description = "Search flights by departure and arrival cities")
    public ResponseEntity<PageResponseDTO<FlightDTO>> searchFlights(
            @Parameter(description = "Departure city", required = true) @RequestParam String departureCity,
            @Parameter(description = "Arrival city", required = true) @RequestParam String arrivalCity,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        log.info("READ - Search flights from {} to {}", departureCity, arrivalCity);
        PageResponseDTO<FlightDTO> flights = flightService.searchFlights(departureCity, arrivalCity, page, size);
        return ResponseEntity.ok(flights);
    }

    @GetMapping("/airline/{airline}")
    @Operation(summary = "Get flights by airline", description = "Retrieves all flights for a specific airline")
    public ResponseEntity<List<FlightDTO>> getFlightsByAirline(
            @Parameter(description = "Airline name", required = true) @PathVariable String airline) {
        log.info("READ - Get flights by airline: {}", airline);
        List<FlightDTO> flights = flightService.getFlightsByAirline(airline);
        return ResponseEntity.ok(flights);
    }

    @GetMapping("/date-range")
    @Operation(summary = "Get flights by date range", description = "Retrieves flights within a date range")
    public ResponseEntity<List<FlightDTO>> getFlightsByDateRange(
            @Parameter(description = "Start date (ISO format)", required = true)
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startDate,
            @Parameter(description = "End date (ISO format)", required = true)
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime endDate) {
        log.info("READ - Get flights between {} and {}", startDate, endDate);
        List<FlightDTO> flights = flightService.getFlightsByDateRange(startDate, endDate);
        return ResponseEntity.ok(flights);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update a flight", description = "Updates an existing flight")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Flight updated successfully"),
            @ApiResponse(responseCode = "404", description = "Flight not found")
    })
    public ResponseEntity<FlightDTO> updateFlight(
            @Parameter(description = "Flight ID", required = true) @PathVariable Long id,
            @Valid @RequestBody FlightDTO flightDTO) {
        log.info("UPDATE - Flight: {}", id);
        FlightDTO updatedFlight = flightService.updateFlight(id, flightDTO);
        return ResponseEntity.ok(updatedFlight);
    }

    @PatchMapping("/{id}/status")
    @Operation(summary = "Update flight status", description = "Updates the status of a flight")
    public ResponseEntity<Void> updateFlightStatus(
            @Parameter(description = "Flight ID", required = true) @PathVariable Long id,
            @Parameter(description = "New status", required = true)
            @RequestParam Flight.FlightStatus status) {
        log.info("UPDATE - Flight status: {} to {}", id, status);
        flightService.updateFlightStatus(id, status);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a flight", description = "Deletes a flight from the system")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Flight deleted successfully"),
            @ApiResponse(responseCode = "404", description = "Flight not found")
    })
    public ResponseEntity<Void> deleteFlight(
            @Parameter(description = "Flight ID", required = true) @PathVariable Long id) {
        log.info("DELETE - Flight: {}", id);
        flightService.deleteFlight(id);
        return ResponseEntity.noContent().build();
    }
}
