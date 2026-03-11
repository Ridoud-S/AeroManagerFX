package com.svja.itc.aeromanager.modules.airport.application.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AirportResponseDTO {
    private Long id;
    private String name;
    private String city;
    private String country;
    private String iataCode;
    private String icaoCode;
}