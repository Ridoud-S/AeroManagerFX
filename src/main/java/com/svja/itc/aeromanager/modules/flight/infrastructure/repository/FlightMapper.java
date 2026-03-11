package com.svja.itc.aeromanager.modules.flight.infrastructure.repository;


import com.svja.itc.aeromanager.modules.flight.application.dto.FlightResponseDTO;
import com.svja.itc.aeromanager.modules.flight.domain.Flight;
import org.mapstruct.*;
import org.mapstruct.factory.Mappers;

@Mapper
public interface FlightMapper {

    FlightMapper INSTANCE = Mappers.getMapper(FlightMapper.class);

    @Mapping(target = "aircraftRegistrationNumber", source = "aircraft.registrationNumber")
    @Mapping(target = "originAirportIataCode", source = "originAirport.iataCode")
    @Mapping(target = "destinationAirportIataCode", source = "destinationAirport.iataCode")
    FlightResponseDTO toResponseDTO(Flight flight);
}
