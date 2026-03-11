package com.svja.itc.aeromanager.modules.aircraft.infrastructure.mapper;

import com.svja.itc.aeromanager.modules.aircraft.application.dto.AircraftRequestDTO;
import com.svja.itc.aeromanager.modules.aircraft.application.dto.AircraftResponseDTO;
import com.svja.itc.aeromanager.modules.aircraft.domain.Aircraft;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper
public interface AircraftMapper {

    AircraftMapper INSTANCE = Mappers.getMapper(AircraftMapper.class);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "flights", ignore = true)
    Aircraft toEntity(AircraftRequestDTO dto);

    AircraftResponseDTO toResponseDTO(Aircraft aircraft);
}