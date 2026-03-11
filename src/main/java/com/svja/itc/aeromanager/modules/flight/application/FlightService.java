package com.svja.itc.aeromanager.modules.flight.application;


import com.svja.itc.aeromanager.modules.aircraft.domain.Aircraft;
import com.svja.itc.aeromanager.modules.aircraft.domain.AircraftStatus;
import com.svja.itc.aeromanager.modules.aircraft.domain.repository.AircraftRepository;
import com.svja.itc.aeromanager.modules.aircraft.infrastructure.repository.AircraftRepositoryImpl;
import com.svja.itc.aeromanager.modules.airport.domain.Airport;
import com.svja.itc.aeromanager.modules.airport.domain.repository.AirportRepository;
import com.svja.itc.aeromanager.modules.airport.infrastructure.repository.AirportRepositoryImpl;
import com.svja.itc.aeromanager.modules.flight.application.dto.FlightRequestDTO;
import com.svja.itc.aeromanager.modules.flight.application.dto.FlightResponseDTO;
import com.svja.itc.aeromanager.modules.flight.domain.Flight;
import com.svja.itc.aeromanager.modules.flight.domain.repository.FlightRepository;
import com.svja.itc.aeromanager.modules.flight.infrastructure.repository.FlightMapper;
import com.svja.itc.aeromanager.modules.flight.infrastructure.repository.FlightRepositoryImpl;
import com.svja.itc.aeromanager.core.exception.AeroManagerExceptions;
import jakarta.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

public class FlightService {

    private static final Logger log = LoggerFactory.getLogger(FlightService.class);

    private final FlightRepository flightRepository;
    private final AircraftRepository aircraftRepository;
    private final AirportRepository airportRepository;
    private final FlightMapper flightMapper;

    public FlightService() {
        this.flightRepository = new FlightRepositoryImpl();
        this.aircraftRepository = new AircraftRepositoryImpl();
        this.airportRepository = new AirportRepositoryImpl();
        this.flightMapper = FlightMapper.INSTANCE;
    }

    @Transactional
    public FlightResponseDTO save(FlightRequestDTO dto) {
        log.info("Saving flight: {}", dto.flightNumber());

        Aircraft aircraft = resolveAircraft(dto.aircraftId());
        Airport origin = resolveAirport(dto.originAirportId());
        Airport destination = resolveAirport(dto.destinationAirportId());
        log.info("Aircraft status: {}", aircraft.getStatus());

        validateFlightTimes(dto);
        validateAircraftActive(aircraft);
        validateDifferentAirports(dto.originAirportId(), dto.destinationAirportId());

        Flight flight = Flight.builder()
                .flightNumber(dto.flightNumber())
                .departureTime(dto.departureTime())
                .arrivalTime(dto.arrivalTime())
                .status(dto.status())
                .aircraft(aircraft)
                .originAirport(origin)
                .destinationAirport(destination)
                .build();

        log.info("Aircraft ID: {}", dto.aircraftId());
        log.info("Origin ID: {}", dto.originAirportId());
        log.info("Destination ID: {}", dto.destinationAirportId());
        return flightMapper.toResponseDTO(flightRepository.save(flight));
    }

    public FlightResponseDTO findById(Long id) {
        log.info("Looking up flight with id: {}", id);
        return flightMapper.toResponseDTO(
                flightRepository.findById(id)
                        .orElseThrow(() -> new AeroManagerExceptions.EntityNotFoundException("Flight", id))
        );
    }

    public List<FlightResponseDTO> findAll() {
        log.info("Fetching all flights");
        return flightRepository.findAll()
                .stream()
                .map(flightMapper::toResponseDTO)
                .toList();
    }

    public FlightResponseDTO update(Long id, FlightRequestDTO dto) {
        log.info("Updating flight with id: {}", id);

        Flight existing = flightRepository.findById(id)
                .orElseThrow(() -> new AeroManagerExceptions.EntityNotFoundException("Flight", id));

        Aircraft aircraft = resolveAircraft(dto.aircraftId());
        Airport origin = resolveAirport(dto.originAirportId());
        Airport destination = resolveAirport(dto.destinationAirportId());

        validateFlightTimes(dto);
        validateAircraftActive(aircraft);
        validateDifferentAirports(dto.originAirportId(), dto.destinationAirportId());

        existing.setFlightNumber(dto.flightNumber());
        existing.setDepartureTime(dto.departureTime());
        existing.setArrivalTime(dto.arrivalTime());
        existing.setStatus(dto.status());
        existing.setAircraft(aircraft);
        existing.setOriginAirport(origin);
        existing.setDestinationAirport(destination);

        return flightMapper.toResponseDTO(flightRepository.save(existing));
    }

    public void delete(Long id) {
        log.info("Deleting flight with id: {}", id);
        Flight existing = flightRepository.findById(id)
                .orElseThrow(() -> new AeroManagerExceptions.EntityNotFoundException("Flight", id));
        flightRepository.delete(existing);
    }

    // --- Private helpers ---

    private Aircraft resolveAircraft(Long aircraftId) {
        return aircraftRepository.findById(aircraftId)
                .orElseThrow(() -> new AeroManagerExceptions.EntityNotFoundException("Aircraft", aircraftId));
    }

    private Airport resolveAirport(Long airportId) {
        return airportRepository.findById(airportId)
                .orElseThrow(() -> new AeroManagerExceptions.EntityNotFoundException("Airport", airportId));
    }

    private void validateFlightTimes(FlightRequestDTO dto) {
        if (!dto.departureTime().isBefore(dto.arrivalTime())) {
            throw new AeroManagerExceptions.InvalidFlightTimeException(dto.flightNumber());
        }
    }

    private void validateAircraftActive(Aircraft aircraft) {
        if (aircraft.getStatus() != AircraftStatus.ACTIVE) {
            throw new AeroManagerExceptions.AircraftNotAvailableException(aircraft.getId());
        }
    }

    private void validateDifferentAirports(Long originId, Long destinationId) {
        if (originId.equals(destinationId)) {
            throw new AeroManagerExceptions.SameAirportException();
        }
    }
}