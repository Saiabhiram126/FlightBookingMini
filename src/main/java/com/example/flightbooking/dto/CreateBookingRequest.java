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
@Schema(description = "Create Booking Request")
public class CreateBookingRequest {

    @Schema(description = "Passenger ID", example = "1", required = true)
    private Long passengerId;

    @Schema(description = "Flight ID", example = "1", required = true)
    private Long flightId;

    @Schema(description = "Number of seats", example = "2", required = true)
    private Integer numberOfSeats;

    @Schema(description = "Special requests", example = "Window seat preferred")
    private String specialRequests;
}
