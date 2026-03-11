package com.svja.itc.aeromanager.modules.airport.domain;

import com.svja.itc.aeromanager.modules.flight.domain.Flight;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.util.ArrayList;
import java.util.List;
@Entity
@Table(name = "airport")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
@Access(AccessType.FIELD)
public class Airport {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(nullable = false)
    private String name;

    @NotBlank
    @Column(nullable = false)
    private String city;

    @NotBlank
    @Column(nullable = false)
    private String country;

    @NotBlank
    @Column(nullable = false, unique = true, length = 3)
    private String iataCode;

    @NotBlank
    @Column(nullable = false, unique = true, length = 4)
    private String icaoCode;

    @Builder.Default
    @OneToMany(mappedBy = "originAirport", fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    private List<Flight> departingFlights = new ArrayList<>();

    @Builder.Default
    @OneToMany(mappedBy = "destinationAirport", fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    private List<Flight> arrivingFlights = new ArrayList<>();
}