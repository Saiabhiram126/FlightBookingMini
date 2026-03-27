package com.example.flightbooking.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Flight Data Transfer Object")
public class FlightDTO {

    @Schema(description = "Flight ID", example = "1")
    private Long id;

    @NotBlank(message = "Flight number is required")
    @Schema(description = "Flight number", example = "AI101")
    private String flightNumber;

    @NotBlank(message = "Airline is required")
    @Schema(description = "Airline name", example = "Air India")
    private String airline;

    @NotBlank(message = "Departure city is required")
    @Schema(description = "Departure city", example = "New Delhi")
    private String departureCity;

    @NotBlank(message = "Arrival city is required")
    @Schema(description = "Arrival city", example = "Mumbai")
    private String arrivalCity;

    @Schema(description = "Total seats", example = "180")
    private Integer totalSeats;

    @Schema(description = "Available seats", example = "45")
    private Integer availableSeats;

    @Schema(description = "Price per seat", example = "5000.50")
    private BigDecimal pricePerSeat;

    @Schema(description = "Departure time", example = "2026-04-01T10:30:00")
    private LocalDateTime departureTime;

    @Schema(description = "Arrival time", example = "2026-04-01T13:00:00")
    private LocalDateTime arrivalTime;

    @Schema(description = "Flight status", example = "SCHEDULED", allowableValues = {"SCHEDULED", "IN_FLIGHT", "COMPLETED", "CANCELLED"})
    private String status;

    @Schema(description = "Creation timestamp", example = "2026-03-27T10:00:00")
    private LocalDateTime createdAt;

    @Schema(description = "Last update timestamp", example = "2026-03-27T10:00:00")
    private LocalDateTime updatedAt;
}
