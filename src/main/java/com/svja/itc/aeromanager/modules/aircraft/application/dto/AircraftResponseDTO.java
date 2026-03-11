package com.svja.itc.aeromanager.modules.aircraft.application.dto;

import com.svja.itc.aeromanager.modules.aircraft.domain.AircraftStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AircraftResponseDTO {
    private Long id;
    private String model;
    private String manufacturer;
    private Integer capacity;
    private String registrationNumber;
    private Integer manufactureYear;
    private AircraftStatus status;
}