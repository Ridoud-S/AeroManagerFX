package com.svja.itc.aeromanager.modules.airport.infrastructure.mapper;

import com.svja.itc.aeromanager.modules.airport.application.dto.AirportRequestDTO;
import com.svja.itc.aeromanager.modules.airport.application.dto.AirportResponseDTO;
import com.svja.itc.aeromanager.modules.airport.domain.Airport;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper
public interface AirportMapper {

    AirportMapper INSTANCE = Mappers.getMapper(AirportMapper.class);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "departingFlights", ignore = true)
    @Mapping(target = "arrivingFlights", ignore = true)
    Airport toEntity(AirportRequestDTO dto);

    AirportResponseDTO toResponseDTO(Airport airport);
}