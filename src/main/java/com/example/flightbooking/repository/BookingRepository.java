package com.example.flightbooking.repository;

import com.example.flightbooking.entity.Booking;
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
public interface BookingRepository extends JpaRepository<Booking, Long> {

    Optional<Booking> findByBookingReference(String bookingReference);

    Page<Booking> findByPassengerId(Long passengerId, Pageable pageable);

    Page<Booking> findByFlightId(Long flightId, Pageable pageable);

    List<Booking> findByStatus(Booking.BookingStatus status);

    @Query("SELECT b FROM Booking b WHERE b.status = 'CONFIRMED' AND b.flight.id = :flightId")
    List<Booking> findConfirmedBookingsByFlightId(@Param("flightId") Long flightId);

    @Query("SELECT COUNT(b) FROM Booking b WHERE b.flight.id = :flightId AND b.status IN ('PENDING', 'CONFIRMED')")
    Integer countActiveBookingsByFlightId(@Param("flightId") Long flightId);

    @Query("SELECT b FROM Booking b WHERE b.createdAt BETWEEN :startDate AND :endDate")
    Page<Booking> findByCreatedDateRange(
            @Param("startDate") LocalDateTime startDate,
            @Param("endDate") LocalDateTime endDate,
            Pageable pageable);

    @Query("SELECT b FROM Booking b WHERE b.passenger.id = :passengerId AND b.status = :status")
    List<Booking> findByPassengerAndStatus(
            @Param("passengerId") Long passengerId,
            @Param("status") Booking.BookingStatus status);
}
