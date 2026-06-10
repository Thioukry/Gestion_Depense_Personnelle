package org.example.gestion_finances_personnelles.Controller;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.example.gestion_finances_personnelles.DAO.DepenseDAO;

import java.io.IOException;

    @WebServlet("/supprimer-depense")
    public class SupprimerDepenseServlet extends HttpServlet {

        private final DepenseDAO depenseDAO = new DepenseDAO();

        @Override
        protected void doGet(HttpServletRequest request, HttpServletResponse response)
                throws ServletException, IOException {

            HttpSession session = request.getSession(false);

            if (session == null || session.getAttribute("utilisateurConnecte") == null) {
                response.sendRedirect("index.jsp");
                return;
            }


            String idParam = request.getParameter("id");
            if (idParam != null && !idParam.isEmpty()) {
                Long id = Long.parseLong(idParam);
                depenseDAO.supprimer(id);
            }


            response.sendRedirect("dashboard.jsp");
        }

}
