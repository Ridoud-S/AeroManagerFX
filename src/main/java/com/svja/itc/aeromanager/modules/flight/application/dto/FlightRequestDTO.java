package com.svja.itc.aeromanager.modules.flight.application.dto;

import com.svja.itc.aeromanager.modules.flight.domain.StatusFlight;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

public record FlightRequestDTO(

        @NotBlank
        String flightNumber,

        @NotNull
        LocalDateTime departureTime,

        @NotNull
        LocalDateTime arrivalTime,

        @NotNull
        StatusFlight status,

        @NotNull
        Long aircraftId,

        @NotNull
        Long originAirportId,

        @NotNull
        Long destinationAirportId
) {}