package com.example.flightbooking.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "flights", indexes = {
    @Index(name = "idx_flight_number", columnList = "flight_number"),
    @Index(name = "idx_departure_city", columnList = "departure_city")
})
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString(exclude = {})
@EqualsAndHashCode(of = "id")
public class Flight {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Flight number is required")
    @Column(nullable = false, unique = true, length = 10)
    private String flightNumber;

    @NotBlank(message = "Airline is required")
    @Column(nullable = false, length = 100)
    private String airline;

    @NotBlank(message = "Departure city is required")
    @Column(nullable = false, length = 100)
    private String departureCity;

    @NotBlank(message = "Arrival city is required")
    @Column(nullable = false, length = 100)
    private String arrivalCity;

    @Positive(message = "Total seats must be greater than 0")
    @Column(nullable = false)
    private Integer totalSeats;

    @PositiveOrZero(message = "Available seats cannot be negative")
    @Column(nullable = false)
    private Integer availableSeats;

    @DecimalMin(value = "0.01", message = "Price must be greater than 0")
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal pricePerSeat;

    @Column(nullable = false)
    private LocalDateTime departureTime;

    @Column(nullable = false)
    private LocalDateTime arrivalTime;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private FlightStatus status;

    @CreationTimestamp
    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(nullable = false)
    private LocalDateTime updatedAt;

    public enum FlightStatus {
        SCHEDULED, IN_FLIGHT, COMPLETED, CANCELLED
    }

    public boolean isAvailable() {
        return availableSeats > 0 && status == FlightStatus.SCHEDULED;
    }

    public void decreaseAvailableSeats(Integer count) {
        if (this.availableSeats >= count) {
            this.availableSeats -= count;
        } else {
            throw new IllegalArgumentException("Not enough available seats");
        }
    }

    public void increaseAvailableSeats(Integer count) {
        this.availableSeats += count;
    }
}
