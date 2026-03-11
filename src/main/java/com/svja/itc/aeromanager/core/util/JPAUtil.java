package com.svja.itc.aeromanager.core.util;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class JPAUtil {

    private static final Logger log = LoggerFactory.getLogger(JPAUtil.class);
    private static final String PERSISTENCE_UNIT_NAME = "aeroops-pu";
    private static EntityManagerFactory emf;

    private JPAUtil() {}

    public static EntityManagerFactory getEntityManagerFactory() {
        if (emf == null || !emf.isOpen()) {
            log.info("Initializing EntityManagerFactory for persistence unit: {}", PERSISTENCE_UNIT_NAME);
            emf = Persistence.createEntityManagerFactory(PERSISTENCE_UNIT_NAME);
        }
        return emf;
    }

    public static void close() {
        if (emf != null && emf.isOpen()) {
            log.info("Closing EntityManagerFactory");
            emf.close();
        }
    }
}
