package com.svja.itc.aeromanager.modules.airport.domain.repository;

import com.svja.itc.aeromanager.modules.airport.domain.Airport;

import java.util.List;
import java.util.Optional;

public interface AirportRepository {

    Airport save(Airport airport);

    Optional<Airport> findById(Long id);

    List<Airport> findAll();

    void delete(Airport airport);
}
