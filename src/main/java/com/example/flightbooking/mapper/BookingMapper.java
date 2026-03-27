package com.example.flightbooking.mapper;

import com.example.flightbooking.dto.BookingDTO;
import com.example.flightbooking.entity.Booking;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@AllArgsConstructor
public class BookingMapper {

    private PassengerMapper passengerMapper;
    private FlightMapper flightMapper;

    public BookingDTO toDTO(Booking booking) {
        if (booking == null) {
            return null;
        }

        return BookingDTO.builder()
                .id(booking.getId())
                .bookingReference(booking.getBookingReference())
                .passengerId(booking.getPassenger() != null ? booking.getPassenger().getId() : null)
                .passenger(passengerMapper.toDTO(booking.getPassenger()))
                .flightId(booking.getFlight() != null ? booking.getFlight().getId() : null)
                .flight(flightMapper.toDTO(booking.getFlight()))
                .numberOfSeats(booking.getNumberOfSeats())
                .totalPrice(booking.getTotalPrice())
                .status(booking.getStatus().toString())
                .specialRequests(booking.getSpecialRequests())
                .createdAt(booking.getCreatedAt())
                .updatedAt(booking.getUpdatedAt())
                .build();
    }

    public Booking toEntity(BookingDTO dto) {
        if (dto == null) {
            return null;
        }

        return Booking.builder()
                .id(dto.getId())
                .bookingReference(dto.getBookingReference())
                .passenger(passengerMapper.toEntity(dto.getPassenger()))
                .flight(flightMapper.toEntity(dto.getFlight()))
                .numberOfSeats(dto.getNumberOfSeats())
                .totalPrice(dto.getTotalPrice())
                .status(Booking.BookingStatus.valueOf(dto.getStatus()))
                .specialRequests(dto.getSpecialRequests())
                .createdAt(dto.getCreatedAt())
                .updatedAt(dto.getUpdatedAt())
                .build();
    }

    public List<BookingDTO> toDTOList(List<Booking> bookings) {
        return bookings.stream().map(this::toDTO).toList();
    }

    public List<Booking> toEntityList(List<BookingDTO> dtos) {
        return dtos.stream().map(this::toEntity).toList();
    }
}
