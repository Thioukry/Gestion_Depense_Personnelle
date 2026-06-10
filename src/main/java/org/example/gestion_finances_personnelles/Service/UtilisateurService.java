package org.example.gestion_finances_personnelles.Service;

import org.example.gestion_finances_personnelles.DAO.UtilisateurDAO;
import org.example.gestion_finances_personnelles.Model.Utilisateur;
import org.mindrot.jbcrypt.BCrypt;


public class UtilisateurService {


        private final UtilisateurDAO utilisateurDAO = new UtilisateurDAO();


    public boolean inscrireUtilisateur(String nom, String email, String motDePasse, String devise) {

        if (utilisateurDAO.trouverParEmail(email) != null) {
            return false;
        }


        String motDePasseHache = BCrypt.hashpw(motDePasse, BCrypt.gensalt());

        Utilisateur nouvelUtilisateur = new Utilisateur();

        nouvelUtilisateur.setEmail(email);
        nouvelUtilisateur.setMotDePasse(motDePasseHache);
        nouvelUtilisateur.setNomAffichage(nom);
        nouvelUtilisateur.setDevise(devise);
        nouvelUtilisateur.setBudget(0.0);

        utilisateurDAO.inscription(nouvelUtilisateur);
        return true;
    }


        public Utilisateur connecterUtilisateur(String email, String motDePasseClair) {
            Utilisateur utilisateur = utilisateurDAO.trouverParEmail(email);

            if (utilisateur != null) {

                if (BCrypt.checkpw(motDePasseClair, utilisateur.getMotDePasse())) {
                    return utilisateur;
                }
            }
            return null;
        }

}
