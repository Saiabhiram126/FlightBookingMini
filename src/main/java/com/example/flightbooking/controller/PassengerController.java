package com.example.flightbooking.controller;

import com.example.flightbooking.dto.PageResponseDTO;
import com.example.flightbooking.dto.PassengerDTO;
import com.example.flightbooking.service.PassengerService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/api/v1/passengers")
@Tag(name = "Passenger Management", description = "APIs for managing passengers")
public class PassengerController {

    private final PassengerService passengerService;

    public PassengerController(PassengerService passengerService) {
        this.passengerService = passengerService;
    }

    @PostMapping
    @Operation(summary = "Create a new passenger", description = "Registers a new passenger in the system")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Passenger created successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid input or duplicate email/passport")
    })
    public ResponseEntity<PassengerDTO> createPassenger(@Valid @RequestBody PassengerDTO passengerDTO) {
        log.info("CREATE - New passenger: {}", passengerDTO.getEmail());
        PassengerDTO passenger = passengerService.createPassenger(passengerDTO);
        return new ResponseEntity<>(passenger, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get passenger by ID", description = "Retrieves a specific passenger by ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Passenger found"),
            @ApiResponse(responseCode = "404", description = "Passenger not found")
    })
    public ResponseEntity<PassengerDTO> getPassengerById(
            @Parameter(description = "Passenger ID", required = true) @PathVariable Long id) {
        log.info("READ - Get passenger: {}", id);
        PassengerDTO passenger = passengerService.getPassengerById(id);
        return ResponseEntity.ok(passenger);
    }

    @GetMapping("/email/{email}")
    @Operation(summary = "Get passenger by email", description = "Retrieves a passenger by their email address")
    public ResponseEntity<PassengerDTO> getPassengerByEmail(
            @Parameter(description = "Email address", required = true) @PathVariable String email) {
        log.info("READ - Get passenger by email: {}", email);
        PassengerDTO passenger = passengerService.getPassengerByEmail(email);
        return ResponseEntity.ok(passenger);
    }

    @GetMapping("/passport/{passportNumber}")
    @Operation(summary = "Get passenger by passport", description = "Retrieves a passenger by passport number")
    public ResponseEntity<PassengerDTO> getPassengerByPassport(
            @Parameter(description = "Passport number", required = true) @PathVariable String passportNumber) {
        log.info("READ - Get passenger by passport: {}", passportNumber);
        PassengerDTO passenger = passengerService.getPassengerByPassport(passportNumber);
        return ResponseEntity.ok(passenger);
    }

    @GetMapping
    @Operation(summary = "Get all passengers", description = "Retrieves all passengers with pagination")
    public ResponseEntity<PageResponseDTO<PassengerDTO>> getAllPassengers(
            @Parameter(description = "Page number (0-indexed)") @RequestParam(defaultValue = "0") int page,
            @Parameter(description = "Page size") @RequestParam(defaultValue = "20") int size) {
        log.info("READ - Get all passengers, page: {}, size: {}", page, size);
        PageResponseDTO<PassengerDTO> passengers = passengerService.getAllPassengers(page, size);
        return ResponseEntity.ok(passengers);
    }

    @GetMapping("/search")
    @Operation(summary = "Search passengers", description = "Search passengers by name or email")
    public ResponseEntity<PageResponseDTO<PassengerDTO>> searchPassengers(
            @Parameter(description = "Search term", required = true) @RequestParam String searchTerm,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        log.info("READ - Search passengers: {}", searchTerm);
        PageResponseDTO<PassengerDTO> passengers = passengerService.searchPassengers(searchTerm, page, size);
        return ResponseEntity.ok(passengers);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update a passenger", description = "Updates an existing passenger's information")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Passenger updated successfully"),
            @ApiResponse(responseCode = "404", description = "Passenger not found")
    })
    public ResponseEntity<PassengerDTO> updatePassenger(
            @Parameter(description = "Passenger ID", required = true) @PathVariable Long id,
            @Valid @RequestBody PassengerDTO passengerDTO) {
        log.info("UPDATE - Passenger: {}", id);
        PassengerDTO updatedPassenger = passengerService.updatePassenger(id, passengerDTO);
        return ResponseEntity.ok(updatedPassenger);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a passenger", description = "Removes a passenger from the system")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Passenger deleted successfully"),
            @ApiResponse(responseCode = "404", description = "Passenger not found")
    })
    public ResponseEntity<Void> deletePassenger(
            @Parameter(description = "Passenger ID", required = true) @PathVariable Long id) {
        log.info("DELETE - Passenger: {}", id);
        passengerService.deletePassenger(id);
        return ResponseEntity.noContent().build();
    }
}
