package com.svja.itc.aeromanager.modules.flight.domain.repository;


import com.svja.itc.aeromanager.modules.flight.domain.Flight;

import java.util.List;
import java.util.Optional;

public interface FlightRepository {

    Flight save(Flight flight);

    Optional<Flight> findById(Long id);

    List<Flight> findAll();

    void delete(Flight flight);
}