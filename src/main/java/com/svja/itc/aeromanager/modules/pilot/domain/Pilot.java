package com.svja.itc.aeromanager.modules.pilot.domain;


import com.svja.itc.aeromanager.modules.flight.domain.Flight;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Pilot {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    private String firstName;

    @NotBlank
    private String lastName;

    @NotBlank
    private String licenseNumber;

    @NotBlank
    private String licenseType;

    @NotNull
    private Integer experienceYears;

    @NotNull
    private LocalDate hireDate;

    @NotNull
    @Enumerated(EnumType.STRING)
    private PilotStatus status;

    @OneToMany(mappedBy = "pilot", fetch = FetchType.LAZY)
    private List<Flight> flights = new ArrayList<>();
}
