package com.example.flightbooking.repository;

import com.example.flightbooking.entity.Flight;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface FlightRepository extends JpaRepository<Flight, Long> {

    Optional<Flight> findByFlightNumber(String flightNumber);

    Page<Flight> findByDepartureCityAndArrivalCity(
            String departureCity, String arrivalCity, Pageable pageable);

    @Query("SELECT f FROM Flight f WHERE f.departureCity = :departure " +
           "AND f.arrivalCity = :arrival AND f.departureTime >= :startTime " +
           "AND f.departureTime <= :endTime AND f.status = 'SCHEDULED'")
    List<Flight> findAvailableFlights(
            @Param("departure") String departureCity,
            @Param("arrival") String arrivalCity,
            @Param("startTime") LocalDateTime startTime,
            @Param("endTime") LocalDateTime endTime);

    @Query("SELECT f FROM Flight f WHERE f.availableSeats > 0 AND f.status = 'SCHEDULED'")
    Page<Flight> findAllAvailableFlights(Pageable pageable);

    List<Flight> findByAirline(String airline);

    @Query("SELECT f FROM Flight f WHERE f.departureTime BETWEEN :startDate AND :endDate")
    List<Flight> findByDepartureDateRange(
            @Param("startDate") LocalDateTime startDate,
            @Param("endDate") LocalDateTime endDate);
}
