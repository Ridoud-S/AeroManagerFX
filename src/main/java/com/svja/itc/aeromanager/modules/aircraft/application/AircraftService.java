package com.svja.itc.aeromanager.modules.aircraft.application;

import com.svja.itc.aeromanager.modules.aircraft.application.dto.AircraftRequestDTO;
import com.svja.itc.aeromanager.modules.aircraft.application.dto.AircraftResponseDTO;
import com.svja.itc.aeromanager.modules.aircraft.domain.Aircraft;
import com.svja.itc.aeromanager.modules.aircraft.domain.repository.AircraftRepository;
import com.svja.itc.aeromanager.modules.aircraft.infrastructure.mapper.AircraftMapper;
import com.svja.itc.aeromanager.modules.aircraft.infrastructure.repository.AircraftRepositoryImpl;
import com.svja.itc.aeromanager.core.exception.AeroManagerExceptions;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

public class AircraftService {

    private static final Logger log = LoggerFactory.getLogger(AircraftService.class);

    private final AircraftRepository aircraftRepository;
    private final AircraftMapper aircraftMapper;

    public AircraftService() {
        this.aircraftRepository = new AircraftRepositoryImpl();
        this.aircraftMapper = AircraftMapper.INSTANCE;
    }

    public AircraftResponseDTO save(AircraftRequestDTO dto) {
        log.info("Saving aircraft: {}", dto.registrationNumber());
        Aircraft aircraft = aircraftMapper.toEntity(dto);
        return aircraftMapper.toResponseDTO(aircraftRepository.save(aircraft));
    }

    public AircraftResponseDTO findById(Long id) {
        log.info("Looking up aircraft with id: {}", id);
        return aircraftMapper.toResponseDTO(
                aircraftRepository.findById(id)
                        .orElseThrow(() -> new AeroManagerExceptions.EntityNotFoundException("Aircraft", id))
        );
    }

    public List<AircraftResponseDTO> findAll() {
        log.info("Fetching all aircraft");
        return aircraftRepository.findAll()
                .stream()
                .map(aircraftMapper::toResponseDTO)
                .toList();
    }

    public AircraftResponseDTO update(Long id, AircraftRequestDTO dto) {
        log.info("Updating aircraft with id: {}", id);
        Aircraft existing = aircraftRepository.findById(id)
                .orElseThrow(() -> new AeroManagerExceptions.EntityNotFoundException("Aircraft", id));
        existing.setModel(dto.model());
        existing.setManufacturer(dto.manufacturer());
        existing.setCapacity(dto.capacity());
        existing.setRegistrationNumber(dto.registrationNumber());
        existing.setManufactureYear(dto.manufactureYear());
        existing.setStatus(dto.status());
        return aircraftMapper.toResponseDTO(aircraftRepository.save(existing));
    }

    public void delete(Long id) {
        log.info("Deleting aircraft with id: {}", id);
        Aircraft existing = aircraftRepository.findById(id)
                .orElseThrow(() -> new AeroManagerExceptions.EntityNotFoundException("Aircraft", id));
        aircraftRepository.delete(existing);
        log.info("Aircraft with id: {} deleted successfully. Associated flights have been deleted by cascade.", id);
    }
}