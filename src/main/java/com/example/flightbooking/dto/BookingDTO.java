package com.example.flightbooking.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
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
@Schema(description = "Booking Data Transfer Object")
public class BookingDTO {

    @Schema(description = "Booking ID", example = "1")
    private Long id;

    @Schema(description = "Booking reference", example = "BK123456")
    private String bookingReference;

    @NotNull(message = "Passenger ID is required")
    @Schema(description = "Passenger ID", example = "1")
    private Long passengerId;

    @Schema(description = "Passenger details")
    private PassengerDTO passenger;

    @NotNull(message = "Flight ID is required")
    @Schema(description = "Flight ID", example = "1")
    private Long flightId;

    @Schema(description = "Flight details")
    private FlightDTO flight;

    @Positive(message = "Number of seats must be greater than 0")
    @Schema(description = "Number of seats", example = "2")
    private Integer numberOfSeats;

    @Schema(description = "Total price", example = "10001.00")
    private BigDecimal totalPrice;

    @Schema(description = "Booking status", example = "CONFIRMED", allowableValues = {"PENDING", "CONFIRMED", "CANCELLED", "COMPLETED"})
    private String status;

    @Schema(description = "Special requests", example = "Window seat preferred")
    private String specialRequests;

    @Schema(description = "Creation timestamp", example = "2026-03-27T10:00:00")
    private LocalDateTime createdAt;

    @Schema(description = "Last update timestamp", example = "2026-03-27T10:00:00")
    private LocalDateTime updatedAt;
}
