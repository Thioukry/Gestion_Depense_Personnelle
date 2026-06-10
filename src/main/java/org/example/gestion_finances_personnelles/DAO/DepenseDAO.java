package org.example.gestion_finances_personnelles.DAO;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import org.example.gestion_finances_personnelles.Config.JPAFactory;
import org.example.gestion_finances_personnelles.Model.Depense;

import java.util.List;

    public class DepenseDAO {

        public boolean enregistrer(Depense depense) {
            EntityManager em = JPAFactory.getEntityManager();
            EntityTransaction tx = em.getTransaction();
            try {
                tx.begin();
                em.persist(depense);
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
        public Depense trouverParId(Long id) {
            EntityManager em = JPAFactory.getEntityManager();
            try {
                return em.find(Depense.class, id);
            } finally {
                em.close();
            }
        }
        public List<Depense> listerParUtilisateur(Long utilisateurId) {
            EntityManager em = JPAFactory.getEntityManager();
            try {
                return em.createQuery("SELECT d FROM Depense d WHERE d.utilisateur.id = :userId ORDER BY d.date DESC", Depense.class)
                        .setParameter("userId", utilisateurId)
                        .getResultList();
            } finally {
                em.close();
            }
        }
        public boolean modifier(Depense depense) {
            EntityManager em = JPAFactory.getEntityManager();
            EntityTransaction tx = em.getTransaction();
            try {
                tx.begin();
                em.merge(depense);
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
        public boolean supprimer(Long id) {
            EntityManager em = JPAFactory.getEntityManager();
            EntityTransaction tx = em.getTransaction();
            try {
                tx.begin();
                Depense depense = em.find(Depense.class, id);
                if (depense != null) {
                    em.remove(depense);
                    tx.commit();
                    return true;
                }
                return false;
            } catch (Exception e) {
                if (tx != null && tx.isActive()) tx.rollback();
                e.printStackTrace();
                return false;
            } finally {
                em.close();
            }
        }
        public List<Depense> listerAvecFiltres(Long utilisateurId, Long categorieId, Integer mois, Integer annee) {
            EntityManager em = JPAFactory.getEntityManager();
            try {

                StringBuilder jpql = new StringBuilder("SELECT d FROM Depense d WHERE d.utilisateur.id = :userId");


                if (categorieId != null && categorieId > 0) {
                    jpql.append(" AND d.categorie.id = :catId");
                }
                if (mois != null && mois >= 1 && mois <= 12) {
                    jpql.append(" AND FUNCTION('MONTH', d.date) = :mois");
                }
                if (annee != null) {
                    jpql.append(" AND FUNCTION('YEAR', d.date) = :annee");
                }

                jpql.append(" ORDER BY d.date DESC");

                var query = em.createQuery(jpql.toString(), Depense.class)
                        .setParameter("userId", utilisateurId);


                if (categorieId != null && categorieId > 0) {
                    query.setParameter("catId", categorieId);
                }
                if (mois != null && mois >= 1 && mois <= 12) {
                    query.setParameter("mois", mois);
                }
                if (annee != null) {
                    query.setParameter("annee", annee);
                }

                return query.getResultList();
            } finally {
                em.close();
            }
        }

}
