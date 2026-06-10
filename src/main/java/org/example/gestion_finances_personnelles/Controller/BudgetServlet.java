package org.example.gestion_finances_personnelles.Controller;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.example.gestion_finances_personnelles.Config.JPAFactory;
import org.example.gestion_finances_personnelles.Model.Utilisateur;

import java.io.IOException;

    @WebServlet("/update-budget")
    public class BudgetServlet extends HttpServlet {

        @Override
        protected void doPost(HttpServletRequest request, HttpServletResponse response)
                throws ServletException, IOException {

            HttpSession session = request.getSession(false);
            if (session == null || session.getAttribute("utilisateurConnecte") == null) {
                response.sendRedirect("index.jsp");
                return;
            }

            Utilisateur user = (Utilisateur) session.getAttribute("utilisateurConnecte");
            double nouveauBudget = Double.parseDouble(request.getParameter("budget"));

            EntityManager em = JPAFactory.getEntityManager();
            EntityTransaction tx = em.getTransaction();
            try {
                tx.begin();

                Utilisateur u = em.find(Utilisateur.class, user.getId());
                if (u != null) {
                    u.setBudget(nouveauBudget);
                    em.merge(u);
                    tx.commit();
                    session.setAttribute("utilisateurConnecte", u);
                }
            } catch (Exception e) {
                if (tx != null && tx.isActive()) tx.rollback();
                e.printStackTrace();
            } finally {
                em.close();
            }

            response.sendRedirect("dashboard.jsp");
        }

}
