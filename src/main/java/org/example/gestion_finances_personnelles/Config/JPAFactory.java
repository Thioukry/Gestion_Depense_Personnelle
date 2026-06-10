package org.example.gestion_finances_personnelles.Config;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class JPAFactory {

    private static final EntityManagerFactory emf;

    static {
        try {
            // Doit correspondre au nom dans ton persistence.xml
            emf = Persistence.createEntityManagerFactory("GestionDepensesPU");
        } catch (Throwable ex) {
            System.err.println("Échec de la création de l'EntityManagerFactory : " + ex);
            throw new ExceptionInInitializerError(ex);
        }
    }

    public static EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public static void close() {
        if (emf != null && emf.isOpen()) {
            emf.close();
        }
    }
}