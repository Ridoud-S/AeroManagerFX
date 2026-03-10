package com.svja.itc.aeromanager.modules.aircraft.domain;

import com.svja.itc.aeromanager.modules.flight.domain.Flight;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class Aircraft {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    private String model;

    @NotBlank
    private String manufacturer;

    @NotNull
    private Integer capacity;

    @NotBlank
    private String registrationNumber;

    @NotNull
    private Integer manufactureYear;

    @NotNull
    @Enumerated(EnumType.STRING)
    private AircraftStatus status;

    @OneToMany(mappedBy = "aircraft", fetch = FetchType.LAZY)
    private List<Flight> flights = new ArrayList<>();
}
