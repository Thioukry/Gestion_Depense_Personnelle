package org.example.gestion_finances_personnelles.Controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.example.gestion_finances_personnelles.Model.Utilisateur;
import org.example.gestion_finances_personnelles.Service.UtilisateurService;

import java.io.IOException;

    @WebServlet("/connexion")
    public class ConnexionServlet extends HttpServlet {

        private final UtilisateurService utilisateurService = new UtilisateurService();

        @Override
        protected void doPost(HttpServletRequest request, HttpServletResponse response)
                throws ServletException, IOException {


            String email = request.getParameter("email");
            String password = request.getParameter("password");


            Utilisateur utilisateur = utilisateurService.connecterUtilisateur(email, password);

            if (utilisateur != null) {

                HttpSession session = request.getSession();
                session.setAttribute("utilisateurConnecte", utilisateur);


                response.sendRedirect("dashboard.jsp");
            } else {

                request.setAttribute("erreur", "Email ou mot de passe incorrect.");
                request.getRequestDispatcher("index.jsp").forward(request, response);
            }
        }

}
