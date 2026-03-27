package com.example.flightbooking.repository;

import com.example.flightbooking.entity.Passenger;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PassengerRepository extends JpaRepository<Passenger, Long> {

    Optional<Passenger> findByEmail(String email);

    Optional<Passenger> findByPassportNumber(String passportNumber);

    Page<Passenger> findByFirstNameContainingIgnoreCase(String firstName, Pageable pageable);

    Page<Passenger> findByLastNameContainingIgnoreCase(String lastName, Pageable pageable);

    @Query("SELECT p FROM Passenger p WHERE LOWER(p.firstName) LIKE LOWER(CONCAT('%', :searchTerm, '%')) " +
           "OR LOWER(p.lastName) LIKE LOWER(CONCAT('%', :searchTerm, '%')) " +
           "OR LOWER(p.email) LIKE LOWER(CONCAT('%', :searchTerm, '%'))")
    Page<Passenger> searchPassengers(@Param("searchTerm") String searchTerm, Pageable pageable);

    boolean existsByEmail(String email);

    boolean existsByPassportNumber(String passportNumber);
}
