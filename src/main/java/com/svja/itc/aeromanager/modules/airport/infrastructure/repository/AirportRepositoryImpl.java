package com.svja.itc.aeromanager.modules.airport.infrastructure.repository;

import com.svja.itc.aeromanager.core.util.JPAUtil;
import com.svja.itc.aeromanager.modules.airport.domain.Airport;
import com.svja.itc.aeromanager.modules.airport.domain.repository.AirportRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.Optional;

public class AirportRepositoryImpl implements AirportRepository {

    private static final Logger log = LoggerFactory.getLogger(AirportRepositoryImpl.class);

    @Override
    public Airport save(Airport airport) {
        EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            if (airport.getId() == null) {
                log.debug("Persisting new airport: {}", airport.getIataCode());
                em.persist(airport);
            } else {
                log.debug("Merging existing airport with id: {}", airport.getId());
                airport = em.merge(airport);
            }
            tx.commit();
            return airport;
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            log.error("Error saving airport", e);
            throw e;
        } finally {
            em.close();
        }
    }

    @Override
    public Optional<Airport> findById(Long id) {
        EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager();
        try {
            log.debug("Finding airport by id: {}", id);
            return Optional.ofNullable(em.find(Airport.class, id));
        } finally {
            em.close();
        }
    }

    @Override
    public List<Airport> findAll() {
        EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager();
        try {
            log.debug("Fetching all airports");
            return em.createQuery("SELECT a FROM Airport a", Airport.class)
                    .getResultList();
        } finally {
            em.close();
        }
    }

    @Override
    public void delete(Airport airport) {
        EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            log.debug("Deleting airport with id: {}", airport.getId());
            Airport managed = em.contains(airport) ? airport : em.merge(airport);
            em.remove(managed);
            tx.commit();
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            log.error("Error deleting airport", e);
            throw e;
        } finally {
            em.close();
        }
    }
}