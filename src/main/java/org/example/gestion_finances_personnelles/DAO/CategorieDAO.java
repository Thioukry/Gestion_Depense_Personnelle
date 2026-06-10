package org.example.gestion_finances_personnelles.DAO;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import org.example.gestion_finances_personnelles.Config.JPAFactory;
import org.example.gestion_finances_personnelles.Model.Categorie;

import java.util.List;

    public class CategorieDAO {

        public boolean enregistrer(Categorie categorie) {
            EntityManager em = JPAFactory.getEntityManager();
            EntityTransaction tx = em.getTransaction();
            try {
                tx.begin();
                em.persist(categorie);
                tx.commit();
                return true;
            } catch (Exception e) {
                if (tx != null && tx.isActive()) tx.rollback();
                e.printStackTrace();
                return false;
            } finally {
                em.close();
            }
        }
        public List<Categorie> listerParUtilisateur(Long utilisateurId) {
            EntityManager em = JPAFactory.getEntityManager();
            try {
                return em.createQuery("SELECT c FROM Categorie c WHERE c.utilisateur.id = :userId", Categorie.class)
                        .setParameter("userId", utilisateurId)
                        .getResultList();
            } finally {
                em.close();
            }
        }

}
