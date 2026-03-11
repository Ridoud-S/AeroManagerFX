package com.svja.itc.aeromanager.modules.flight.infrastructure.repository;
import com.svja.itc.aeromanager.core.util.JPAUtil;
import com.svja.itc.aeromanager.modules.flight.domain.Flight;
import com.svja.itc.aeromanager.modules.flight.domain.repository.FlightRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.Optional;

public class FlightRepositoryImpl implements FlightRepository {

    private static final Logger log = LoggerFactory.getLogger(FlightRepositoryImpl.class);

    @Override
    public Flight save(Flight flight) {
        EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            if (flight.getId() == null) {
                log.debug("Persisting new flight: {}", flight.getFlightNumber());
                em.persist(flight);
            } else {
                log.debug("Merging existing flight with id: {}", flight.getId());
                flight = em.merge(flight);
            }
            tx.commit();
            return flight;
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            log.error("Error saving flight", e);
            throw e;
        } finally {
            em.close();
        }
    }

    @Override
    public Optional<Flight> findById(Long id) {
        EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager();
        try {
            log.debug("Finding flight by id: {}", id);
            return Optional.ofNullable(em.find(Flight.class, id));
        } finally {
            em.close();
        }
    }

    @Override
    public List<Flight> findAll() {
        EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager();
        try {
            log.debug("Fetching all flights");

            return em.createQuery("""
            SELECT f FROM Flight f
            JOIN FETCH f.aircraft
            JOIN FETCH f.originAirport
            JOIN FETCH f.destinationAirport
        """, Flight.class).getResultList();

        } finally {
            em.close();
        }
    }

    @Override
    public void delete(Flight flight) {
        EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            log.debug("Deleting flight with id: {}", flight.getId());
            Flight managed = em.contains(flight) ? flight : em.merge(flight);
            em.remove(managed);
            tx.commit();
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            log.error("Error deleting flight", e);
            throw e;
        } finally {
            em.close();
        }
    }
}
