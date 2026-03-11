package com.svja.itc.aeromanager.modules.flight.application.dto;

import com.svja.itc.aeromanager.modules.flight.domain.StatusFlight;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Getter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class FlightResponseDTO {
    private Long id;
    private String flightNumber;
    private LocalDateTime departureTime;
    private LocalDateTime arrivalTime;
    private StatusFlight status;
    private String aircraftRegistrationNumber;
    private String originAirportIataCode;
    private String destinationAirportIataCode;
}