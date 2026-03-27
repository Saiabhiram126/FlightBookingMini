package com.example.flightbooking.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Passenger Data Transfer Object")
public class PassengerDTO {

    @Schema(description = "Passenger ID", example = "1")
    private Long id;

    @NotBlank(message = "First name is required")
    @Schema(description = "First name", example = "John")
    private String firstName;

    @NotBlank(message = "Last name is required")
    @Schema(description = "Last name", example = "Doe")
    private String lastName;

    @Email(message = "Valid email is required")
    @NotBlank(message = "Email is required")
    @Schema(description = "Email address", example = "john.doe@example.com")
    private String email;

    @Pattern(regexp = "^[0-9]{10}$", message = "Phone must be 10 digits")
    @Schema(description = "Phone number", example = "9876543210")
    private String phoneNumber;

    @NotBlank(message = "Passport number is required")
    @Schema(description = "Passport number", example = "ABC123456")
    private String passportNumber;

    @NotBlank(message = "Nationality is required")
    @Schema(description = "Nationality", example = "Indian")
    private String nationality;

    @Schema(description = "Creation timestamp", example = "2026-03-27T10:00:00")
    private LocalDateTime createdAt;

    @Schema(description = "Last update timestamp", example = "2026-03-27T10:00:00")
    private LocalDateTime updatedAt;
}
