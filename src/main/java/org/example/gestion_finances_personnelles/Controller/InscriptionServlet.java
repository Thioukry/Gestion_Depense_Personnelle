package org.example.gestion_finances_personnelles.Controller;


import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.example.gestion_finances_personnelles.Service.UtilisateurService;

import java.io.IOException;

    @WebServlet("/inscription")
    public class InscriptionServlet extends HttpServlet {

        private final UtilisateurService utilisateurService = new UtilisateurService();

        @Override
        protected void doPost(HttpServletRequest request, HttpServletResponse response)
                throws ServletException, IOException {


            String nom = request.getParameter("nom");
            String email = request.getParameter("email");
            String password = request.getParameter("password");
            String fieldDevise = request.getParameter("devise");


            boolean succes = utilisateurService.inscrireUtilisateur(nom, email, password, fieldDevise);

            if (succes) {

                response.sendRedirect("index.jsp");
            } else {

                request.setAttribute("erreur", "Cet email est déjà utilisé.");
                request.getRequestDispatcher("inscription.jsp").forward(request, response);
            }
        }

}
