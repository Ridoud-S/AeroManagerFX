package com.svja.itc.aeromanager.modules.aircraft.infrastructure.repository;


import com.svja.itc.aeromanager.core.util.JPAUtil;
import com.svja.itc.aeromanager.modules.aircraft.domain.Aircraft;
import com.svja.itc.aeromanager.modules.aircraft.domain.repository.AircraftRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.Optional;

public class AircraftRepositoryImpl implements AircraftRepository {

    private static final Logger log = LoggerFactory.getLogger(AircraftRepositoryImpl.class);

    @Override
    public Aircraft save(Aircraft aircraft) {
        EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            if (aircraft.getId() == null) {
                log.debug("Persisting new aircraft: {}", aircraft.getRegistrationNumber());
                em.persist(aircraft);
            } else {
                log.debug("Merging existing aircraft with id: {}", aircraft.getId());
                aircraft = em.merge(aircraft);
            }
            tx.commit();
            return aircraft;
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            log.error("Error saving aircraft", e);
            throw e;
        } finally {
            em.close();
        }
    }

    @Override
    public Optional<Aircraft> findById(Long id) {
        EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager();
        try {
            log.debug("Finding aircraft by id: {}", id);
            return Optional.ofNullable(em.find(Aircraft.class, id));
        } finally {
            em.close();
        }
    }

    @Override
    public List<Aircraft> findAll() {
        EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager();
        try {
            log.debug("Fetching all aircraft");
            return em.createQuery("SELECT a FROM Aircraft a", Aircraft.class)
                    .getResultList();
        } finally {
            em.close();
        }
    }

    @Override
    public void delete(Aircraft aircraft) {
        EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            log.debug("Deleting aircraft with id: {}", aircraft.getId());
            Aircraft managed = em.contains(aircraft) ? aircraft : em.merge(aircraft);
            em.remove(managed);
            tx.commit();
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            log.error("Error deleting aircraft", e);
            throw e;
        } finally {
            em.close();
        }
    }
}