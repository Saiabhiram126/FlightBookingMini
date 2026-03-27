package com.example.flightbooking.service;

import com.example.flightbooking.dto.PassengerDTO;
import com.example.flightbooking.dto.PageResponseDTO;
import com.example.flightbooking.entity.Passenger;
import com.example.flightbooking.exception.ResourceNotFoundException;
import com.example.flightbooking.mapper.PassengerMapper;
import com.example.flightbooking.repository.PassengerRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
@Transactional
public class PassengerService {

    private final PassengerRepository passengerRepository;
    private final PassengerMapper passengerMapper;

    public PassengerService(PassengerRepository passengerRepository, PassengerMapper passengerMapper) {
        this.passengerRepository = passengerRepository;
        this.passengerMapper = passengerMapper;
    }

    public PassengerDTO createPassenger(PassengerDTO passengerDTO) {
        log.info("Creating new passenger: {}", passengerDTO.getEmail());

        if (passengerRepository.existsByEmail(passengerDTO.getEmail())) {
            throw new IllegalArgumentException("Passenger with email already exists: " + passengerDTO.getEmail());
        }

        if (passengerRepository.existsByPassportNumber(passengerDTO.getPassportNumber())) {
            throw new IllegalArgumentException("Passenger with passport number already exists");
        }

        Passenger passenger = passengerMapper.toEntity(passengerDTO);
        Passenger savedPassenger = passengerRepository.save(passenger);
        log.info("Passenger created successfully with ID: {}", savedPassenger.getId());
        return passengerMapper.toDTO(savedPassenger);
    }

    @Transactional(readOnly = true)
    public PassengerDTO getPassengerById(Long id) {
        log.debug("Fetching passenger with ID: {}", id);
        Passenger passenger = passengerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Passenger not found with ID: " + id));
        return passengerMapper.toDTO(passenger);
    }

    @Transactional(readOnly = true)
    public PassengerDTO getPassengerByEmail(String email) {
        log.debug("Fetching passenger with email: {}", email);
        Passenger passenger = passengerRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("Passenger not found with email: " + email));
        return passengerMapper.toDTO(passenger);
    }

    @Transactional(readOnly = true)
    public PassengerDTO getPassengerByPassport(String passportNumber) {
        log.debug("Fetching passenger with passport: {}", passportNumber);
        Passenger passenger = passengerRepository.findByPassportNumber(passportNumber)
                .orElseThrow(() -> new ResourceNotFoundException("Passenger not found with passport: " + passportNumber));
        return passengerMapper.toDTO(passenger);
    }

    @Transactional(readOnly = true)
    public PageResponseDTO<PassengerDTO> getAllPassengers(int page, int size) {
        log.debug("Fetching all passengers - page: {}, size: {}", page, size);
        Pageable pageable = PageRequest.of(page, size, Sort.by("lastName", "firstName").ascending());
        Page<Passenger> passengers = passengerRepository.findAll(pageable);
        return mapToPageResponse(passengers);
    }

    @Transactional(readOnly = true)
    public PageResponseDTO<PassengerDTO> searchPassengers(String searchTerm, int page, int size) {
        log.info("Searching passengers with term: {}", searchTerm);
        Pageable pageable = PageRequest.of(page, size, Sort.by("lastName").ascending());
        Page<Passenger> passengers = passengerRepository.searchPassengers(searchTerm, pageable);
        return mapToPageResponse(passengers);
    }

    public PassengerDTO updatePassenger(Long id, PassengerDTO passengerDTO) {
        log.info("Updating passenger with ID: {}", id);
        Passenger passenger = passengerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Passenger not found with ID: " + id));

        passenger.setFirstName(passengerDTO.getFirstName());
        passenger.setLastName(passengerDTO.getLastName());
        passenger.setPhoneNumber(passengerDTO.getPhoneNumber());
        passenger.setNationality(passengerDTO.getNationality());

        Passenger updatedPassenger = passengerRepository.save(passenger);
        log.info("Passenger updated successfully");
        return passengerMapper.toDTO(updatedPassenger);
    }

    public void deletePassenger(Long id) {
        log.info("Deleting passenger with ID: {}", id);
        Passenger passenger = passengerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Passenger not found with ID: " + id));
        passengerRepository.delete(passenger);
        log.info("Passenger deleted successfully");
    }

    private PageResponseDTO<PassengerDTO> mapToPageResponse(Page<Passenger> page) {
        return PageResponseDTO.<PassengerDTO>builder()
                .content(passengerMapper.toDTOList(page.getContent()))
                .pageNumber(page.getNumber())
                .pageSize(page.getSize())
                .totalElements(page.getTotalElements())
                .totalPages(page.getTotalPages())
                .isFirst(page.isFirst())
                .isLast(page.isLast())
                .hasPrevious(page.hasPrevious())
                .hasNext(page.hasNext())
                .build();
    }
}
