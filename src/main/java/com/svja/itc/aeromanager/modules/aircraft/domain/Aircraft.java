package com.svja.itc.aeromanager.modules.aircraft.domain;

import com.svja.itc.aeromanager.modules.flight.domain.Flight;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "aircraft")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
@Access(AccessType.FIELD)
public class Aircraft {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(nullable = false)
    private String model;

    @NotBlank
    @Column(nullable = false)
    private String manufacturer;

    @NotNull
    @Column(nullable = false)
    private Integer capacity;

    @NotBlank
    @Column(nullable = false, unique = true)
    private String registrationNumber;

    @NotNull
    @Column(nullable = false)
    private Integer manufactureYear;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private AircraftStatus status;

    @Builder.Default
    @OneToMany(mappedBy = "aircraft", fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    private List<Flight> flights = new ArrayList<>();
}