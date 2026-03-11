package com.svja.itc.aeromanager.modules.aircraft.domain.repository;

import com.svja.itc.aeromanager.modules.aircraft.domain.Aircraft;

import java.util.List;
import java.util.Optional;

public interface AircraftRepository {

    Aircraft save(Aircraft aircraft);

    Optional<Aircraft> findById(Long id);

    List<Aircraft> findAll();

    void delete(Aircraft aircraft);
}
