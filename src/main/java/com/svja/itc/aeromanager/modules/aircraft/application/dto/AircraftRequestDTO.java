package com.svja.itc.aeromanager.modules.aircraft.application.dto;

import com.svja.itc.aeromanager.modules.aircraft.domain.AircraftStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record AircraftRequestDTO(

        @NotBlank
        String model,

        @NotBlank
        String manufacturer,

        @NotNull
        Integer capacity,

        @NotBlank
        String registrationNumber,

        @NotNull
        Integer manufactureYear,

        @NotNull
        AircraftStatus status
) {}
