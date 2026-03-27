package com.example.flightbooking.mapper;

import com.example.flightbooking.dto.FlightDTO;
import com.example.flightbooking.entity.Flight;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@AllArgsConstructor
public class FlightMapper {

    public FlightDTO toDTO(Flight flight) {
        if (flight == null) {
            return null;
        }

        return FlightDTO.builder()
                .id(flight.getId())
                .flightNumber(flight.getFlightNumber())
                .airline(flight.getAirline())
                .departureCity(flight.getDepartureCity())
                .arrivalCity(flight.getArrivalCity())
                .totalSeats(flight.getTotalSeats())
                .availableSeats(flight.getAvailableSeats())
                .pricePerSeat(flight.getPricePerSeat())
                .departureTime(flight.getDepartureTime())
                .arrivalTime(flight.getArrivalTime())
                .status(flight.getStatus().toString())
                .createdAt(flight.getCreatedAt())
                .updatedAt(flight.getUpdatedAt())
                .build();
    }

    public Flight toEntity(FlightDTO dto) {
        if (dto == null) {
            return null;
        }

        return Flight.builder()
                .id(dto.getId())
                .flightNumber(dto.getFlightNumber())
                .airline(dto.getAirline())
                .departureCity(dto.getDepartureCity())
                .arrivalCity(dto.getArrivalCity())
                .totalSeats(dto.getTotalSeats())
                .availableSeats(dto.getAvailableSeats())
                .pricePerSeat(dto.getPricePerSeat())
                .departureTime(dto.getDepartureTime())
                .arrivalTime(dto.getArrivalTime())
                .status(Flight.FlightStatus.valueOf(dto.getStatus()))
                .createdAt(dto.getCreatedAt())
                .updatedAt(dto.getUpdatedAt())
                .build();
    }

    public List<FlightDTO> toDTOList(List<Flight> flights) {
        return flights.stream().map(this::toDTO).toList();
    }

    public List<Flight> toEntityList(List<FlightDTO> dtos) {
        return dtos.stream().map(this::toEntity).toList();
    }
}
