package com.svja.itc.aeromanager.modules.passenger.domain;
import com.svja.itc.aeromanager.modules.ticket.domain.Ticket;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class Passenger {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    private String firstName;

    @NotBlank
    private String lastName;

    @NotBlank
    private String passportNumber;

    @NotBlank
    private String nationality;

    @NotNull
    private LocalDate birthDate;

    @Email
    @NotBlank
    private String email;

    @OneToMany(mappedBy = "passenger", fetch = FetchType.LAZY)
    private List<Ticket> tickets = new ArrayList<>();
}
