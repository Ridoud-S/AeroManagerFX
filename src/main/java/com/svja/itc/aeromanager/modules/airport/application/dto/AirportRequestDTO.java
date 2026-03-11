package com.svja.itc.aeromanager.modules.airport.application.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record AirportRequestDTO(

        @NotBlank
        String name,

        @NotBlank
        String city,

        @NotBlank
        String country,

        @NotBlank
        @Size(min = 3, max = 3)
        String iataCode,

        @NotBlank
        @Size(min = 4, max = 4)
        String icaoCode
) {}