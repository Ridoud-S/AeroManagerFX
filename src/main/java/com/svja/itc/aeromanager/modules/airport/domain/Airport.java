package com.svja.itc.aeromanager.modules.airport.domain;

import com.svja.itc.aeromanager.modules.flight.domain.Flight;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table
@Getter
@Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class Airport {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    private String name;

    @NotBlank
    private String city;

    @NotBlank
    private String country;

    @NotBlank
    @Column(length = 3)
    private String iataCode;

    @NotBlank
    @Column(length = 4)
    private String icaoCode;

    @OneToMany(mappedBy = "originAirport", fetch = FetchType.LAZY)
    private List<Flight> departingFlights = new ArrayList<>();

    @OneToMany(mappedBy = "destinationAirport", fetch = FetchType.LAZY)
    private List<Flight> arrivingFlights = new ArrayList<>();
}
