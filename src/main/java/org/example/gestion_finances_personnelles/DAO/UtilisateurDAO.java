package org.example.gestion_finances_personnelles.DAO;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.NoResultException;
import org.example.gestion_finances_personnelles.Config.JPAFactory;
import org.example.gestion_finances_personnelles.Model.Utilisateur;

public class UtilisateurDAO {



        public void inscription(Utilisateur utilisateur) {
            EntityManager em = JPAFactory.getEntityManager();
            EntityTransaction tx = em.getTransaction();
            try {
                tx.begin();
                em.persist(utilisateur);
                tx.commit();
            } catch (Exception e) {
                if (tx != null && tx.isActive()) {
                    tx.rollback();
                }
                e.printStackTrace();
            } finally {
                em.close();
            }
        }

        public Utilisateur trouverParEmail(String email) {
            EntityManager em = JPAFactory.getEntityManager();
            try {
                return em.createQuery("SELECT u FROM Utilisateur u WHERE u.email = :email", Utilisateur.class)
                        .setParameter("email", email)
                        .getSingleResult();
            } catch (NoResultException e) {
                return null;
            } finally {
                em.close();
            }
        }

}
