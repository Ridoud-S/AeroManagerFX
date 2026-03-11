package com.svja.itc.aeromanager.modules.airport.application;
import com.svja.itc.aeromanager.modules.airport.application.dto.AirportRequestDTO;
import com.svja.itc.aeromanager.modules.airport.application.dto.AirportResponseDTO;
import com.svja.itc.aeromanager.modules.airport.domain.Airport;
import com.svja.itc.aeromanager.modules.airport.domain.repository.AirportRepository;
import com.svja.itc.aeromanager.modules.airport.infrastructure.mapper.AirportMapper;
import com.svja.itc.aeromanager.modules.airport.infrastructure.repository.AirportRepositoryImpl;
import com.svja.itc.aeromanager.core.exception.AeroManagerExceptions;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

public class AirportService {

    private static final Logger log = LoggerFactory.getLogger(AirportService.class);

    private final AirportRepository airportRepository;
    private final AirportMapper airportMapper;

    public AirportService() {
        this.airportRepository = new AirportRepositoryImpl();
        this.airportMapper = AirportMapper.INSTANCE;
    }

    public AirportResponseDTO save(AirportRequestDTO dto) {
        log.info("Saving airport: {}", dto.iataCode());
        Airport airport = airportMapper.toEntity(dto);
        return airportMapper.toResponseDTO(airportRepository.save(airport));
    }

    public AirportResponseDTO findById(Long id) {
        log.info("Looking up airport with id: {}", id);
        return airportMapper.toResponseDTO(
                airportRepository.findById(id)
                        .orElseThrow(() -> new AeroManagerExceptions.EntityNotFoundException("Airport", id))
        );
    }

    public List<AirportResponseDTO> findAll() {
        log.info("Fetching all airports");
        return airportRepository.findAll()
                .stream()
                .map(airportMapper::toResponseDTO)
                .toList();
    }

    public AirportResponseDTO update(Long id, AirportRequestDTO dto) {
        log.info("Updating airport with id: {}", id);
        Airport existing = airportRepository.findById(id)
                .orElseThrow(() -> new AeroManagerExceptions.EntityNotFoundException("Airport", id));
        existing.setName(dto.name());
        existing.setCity(dto.city());
        existing.setCountry(dto.country());
        existing.setIataCode(dto.iataCode());
        existing.setIcaoCode(dto.icaoCode());
        return airportMapper.toResponseDTO(airportRepository.save(existing));
    }

    public void delete(Long id) {
        log.info("Deleting airport with id: {}", id);
        Airport existing = airportRepository.findById(id)
                .orElseThrow(() -> new AeroManagerExceptions.EntityNotFoundException("Airport", id));
        airportRepository.delete(existing);
        log.info("Airport with id: {} deleted successfully. Associated flights have been deleted by cascade.", id);
    }
}