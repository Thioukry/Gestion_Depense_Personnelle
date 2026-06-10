package org.example.gestion_finances_personnelles.Service;
import org.example.gestion_finances_personnelles.DAO.CategorieDAO;
import org.example.gestion_finances_personnelles.Model.Categorie;
import org.example.gestion_finances_personnelles.Model.Utilisateur;

import java.util.List;

    public class CategorieService {

        private final CategorieDAO categorieDAO = new CategorieDAO();

        public boolean ajouterCategorie(String nom, Utilisateur utilisateur) {
            if (nom == null || nom.trim().isEmpty() || utilisateur == null) {
                return false;
            }
            Categorie categorie = new Categorie(nom, utilisateur);
            return categorieDAO.enregistrer(categorie);
        }

        public List<Categorie> obtenirCategoriesUtilisateur(Long utilisateurId) {
            return categorieDAO.listerParUtilisateur(utilisateurId);
        }

}
