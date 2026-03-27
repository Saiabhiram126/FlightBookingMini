package com.example.flightbooking.mapper;

import com.example.flightbooking.dto.PassengerDTO;
import com.example.flightbooking.entity.Passenger;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@AllArgsConstructor
public class PassengerMapper {

    public PassengerDTO toDTO(Passenger passenger) {
        if (passenger == null) {
            return null;
        }

        return PassengerDTO.builder()
                .id(passenger.getId())
                .firstName(passenger.getFirstName())
                .lastName(passenger.getLastName())
                .email(passenger.getEmail())
                .phoneNumber(passenger.getPhoneNumber())
                .passportNumber(passenger.getPassportNumber())
                .nationality(passenger.getNationality())
                .createdAt(passenger.getCreatedAt())
                .updatedAt(passenger.getUpdatedAt())
                .build();
    }

    public Passenger toEntity(PassengerDTO dto) {
        if (dto == null) {
            return null;
        }

        return Passenger.builder()
                .id(dto.getId())
                .firstName(dto.getFirstName())
                .lastName(dto.getLastName())
                .email(dto.getEmail())
                .phoneNumber(dto.getPhoneNumber())
                .passportNumber(dto.getPassportNumber())
                .nationality(dto.getNationality())
                .createdAt(dto.getCreatedAt())
                .updatedAt(dto.getUpdatedAt())
                .build();
    }

    public List<PassengerDTO> toDTOList(List<Passenger> passengers) {
        return passengers.stream().map(this::toDTO).toList();
    }

    public List<Passenger> toEntityList(List<PassengerDTO> dtos) {
        return dtos.stream().map(this::toEntity).toList();
    }
}
