package org.example.gestion_finances_personnelles.Controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.example.gestion_finances_personnelles.Model.Utilisateur;
import org.example.gestion_finances_personnelles.Service.CategorieService;

import java.io.IOException;

    @WebServlet("/categories")
    public class CategorieServlet extends HttpServlet {

        private final CategorieService categorieService = new CategorieService();

        @Override
        protected void doPost(HttpServletRequest request, HttpServletResponse response)
                throws ServletException, IOException {

            HttpSession session = request.getSession(false);

            if (session == null || session.getAttribute("utilisateurConnecte") == null) {
                response.sendRedirect("index.jsp");
                return;
            }

            Utilisateur utilisateurConnecte = (Utilisateur) session.getAttribute("utilisateurConnecte");
            String nomCategorie = request.getParameter("nomCategorie");

            boolean succes = categorieService.ajouterCategorie(nomCategorie, utilisateurConnecte);


            response.sendRedirect("dashboard.jsp");
        }
    }


