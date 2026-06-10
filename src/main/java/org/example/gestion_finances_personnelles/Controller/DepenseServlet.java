package org.example.gestion_finances_personnelles.Controller;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.example.gestion_finances_personnelles.Config.JPAFactory;
import org.example.gestion_finances_personnelles.Model.Categorie;
import org.example.gestion_finances_personnelles.Model.Depense;
import org.example.gestion_finances_personnelles.Model.Utilisateur;
import org.example.gestion_finances_personnelles.Service.DepenseService;
import jakarta.persistence.EntityManager;

import java.io.IOException;
import java.time.LocalDate;

    @WebServlet("/depenses")
    public class DepenseServlet extends HttpServlet {

        private final DepenseService depenseService = new DepenseService();

        @Override

        protected void doPost(HttpServletRequest request, HttpServletResponse response)
                throws ServletException, IOException {

            HttpSession session = request.getSession(false);
            if (session == null || session.getAttribute("utilisateurConnecte") == null) {
                response.sendRedirect("index.jsp");
                return;
            }

            Utilisateur utilisateurConnecte = (Utilisateur) session.getAttribute("utilisateurConnecte");


            String idParam = request.getParameter("idDepense");
            double montant = Double.parseDouble(request.getParameter("montant"));
            String description = request.getParameter("description");
            LocalDate date = LocalDate.parse(request.getParameter("date"));
            Long categorieId = Long.parseLong(request.getParameter("categorieId"));


            EntityManager em = JPAFactory.getEntityManager();
            Categorie categorie = em.find(Categorie.class, categorieId);

            if (idParam != null && !idParam.trim().isEmpty()) {

                Long id = Long.parseLong(idParam);
                Depense depenseAModifier = em.find(Depense.class, id);
                em.close();

                if (depenseAModifier != null) {
                    depenseAModifier.setMontant(montant);
                    depenseAModifier.setDescription(description);
                    depenseAModifier.setDate(date);
                    depenseAModifier.setCategorie(categorie);

                    org.example.gestion_finances_personnelles.DAO.DepenseDAO dao = new org.example.gestion_finances_personnelles.DAO.DepenseDAO();
                    dao.modifier(depenseAModifier);
                }
            } else {

                em.close();
                depenseService.ajouterDepense(montant, description, date, categorie, utilisateurConnecte);
            }

            response.sendRedirect("dashboard.jsp");
        }
}
