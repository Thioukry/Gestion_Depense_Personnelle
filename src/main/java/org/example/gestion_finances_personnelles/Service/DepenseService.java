package org.example.gestion_finances_personnelles.Service;

import org.example.gestion_finances_personnelles.DAO.DepenseDAO;
import org.example.gestion_finances_personnelles.Model.Categorie;
import org.example.gestion_finances_personnelles.Model.Depense;
import org.example.gestion_finances_personnelles.Model.Utilisateur;

import java.time.LocalDate;
import java.util.List;

public class DepenseService {

    private final DepenseDAO depenseDAO = new DepenseDAO();


    public boolean ajouterDepense(double montant, String description, LocalDate date, Categorie categorie, Utilisateur utilisateur) {

        if (montant <= 0 || categorie == null || utilisateur == null) {
            return false;
        }

        if (description == null || description.trim().isEmpty()) {
            return false;
        }


        if (date == null) {
            date = LocalDate.now();
        }

        Depense depense = new Depense();
        depense.setMontant(montant);
        depense.setDescription(description.trim());
        depense.setDate(date);
        depense.setCategorie(categorie);
        depense.setUtilisateur(utilisateur);

        return depenseDAO.enregistrer(depense);
    }


    public boolean modifierDepense(Long id, double montant, String description, LocalDate date, Categorie categorie) {

        if (id == null || montant <= 0 || categorie == null || description == null || description.trim().isEmpty()) {
            return false;
        }


        if (date == null) {
            date = LocalDate.now();
        }


        Depense depenseExistante = depenseDAO.trouverParId(id);
        if (depenseExistante == null) {
            return false;
        }
        depenseExistante.setMontant(montant);
        depenseExistante.setDescription(description.trim());
        depenseExistante.setDate(date);
        depenseExistante.setCategorie(categorie);

        return depenseDAO.modifier(depenseExistante);
    }
    public boolean supprimerDepense(Long id) {
        if (id == null) {
            return false;
        }
        return depenseDAO.supprimer(id);
    }


    public List<Depense> obtenirDepensesUtilisateur(Long utilisateurId) {
        if (utilisateurId == null) {
            return null;
        }
        return depenseDAO.listerParUtilisateur(utilisateurId);
    }


    public List<Depense> obtenirDepensesFiltrees(Long utilisateurId, Long categorieId, Integer mois, Integer annee) {
        if (utilisateurId == null) {
            return null;
        }
        return depenseDAO.listerAvecFiltres(utilisateurId, categorieId, mois, annee);
    }
}