package com.example.flightbooking.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Create Flight Request")
public class CreateFlightRequest {

    @Schema(description = "Flight number", example = "AI101", required = true)
    private String flightNumber;

    @Schema(description = "Airline name", example = "Air India", required = true)
    private String airline;

    @Schema(description = "Departure city", example = "New Delhi", required = true)
    private String departureCity;

    @Schema(description = "Arrival city", example = "Mumbai", required = true)
    private String arrivalCity;

    @Schema(description = "Total seats", example = "180", required = true)
    private Integer totalSeats;

    @Schema(description = "Price per seat", example = "5000.50", required = true)
    private java.math.BigDecimal pricePerSeat;

    @Schema(description = "Departure time (ISO format)", example = "2026-04-01T10:30:00", required = true)
    private java.time.LocalDateTime departureTime;

    @Schema(description = "Arrival time (ISO format)", example = "2026-04-01T13:00:00", required = true)
    private java.time.LocalDateTime arrivalTime;
}
