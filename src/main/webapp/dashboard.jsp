<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="org.example.gestion_finances_personnelles.Model.Utilisateur" %>
<%@ page import="org.example.gestion_finances_personnelles.Model.Categorie" %>
<%@ page import="org.example.gestion_finances_personnelles.Model.Depense" %>
<%@ page import="org.example.gestion_finances_personnelles.Service.CategorieService" %>
<%@ page import="org.example.gestion_finances_personnelles.Service.DepenseService" %>
<%@ page import="java.util.List" %>
<%
    Utilisateur user = (Utilisateur) session.getAttribute("utilisateurConnecte");
    if (user == null) {
        response.sendRedirect("index.jsp");
        return;
    }

    CategorieService catService = new CategorieService();
    List<Categorie> listeCategories = catService.obtenirCategoriesUtilisateur(user.getId());


    String catParam = request.getParameter("filtreCategorie");
    String moisParam = request.getParameter("filtreMois");
    String anneeParam = request.getParameter("filtreAnnee");

    Long selCategorieId = (catParam != null && !catParam.isEmpty()) ? Long.parseLong(catParam) : null;
    Integer selMois = (moisParam != null && !moisParam.isEmpty()) ? Integer.parseInt(moisParam) : null;
    Integer selAnnee = (anneeParam != null && !anneeParam.isEmpty()) ? Integer.parseInt(anneeParam) : null;

    DepenseService depService = new DepenseService();
    List<Depense> listeDepenses = depService.obtenirDepensesFiltrees(user.getId(), selCategorieId, selMois, selAnnee);


    double totalDepenses = 0;
    if (listeDepenses != null) {
        for (Depense d : listeDepenses) {
            totalDepenses += d.getMontant();
        }
    }
    double budgetDefini = (user.getBudget() != null) ? user.getBudget() : 0.0;
    double pourcentageBudget = 0.0;
    String couleurBarre = "#28a745";

    if (budgetDefini > 0) {
        pourcentageBudget = (totalDepenses / budgetDefini) * 100;
        if (pourcentageBudget > 100) pourcentageBudget = 100;

        if (totalDepenses >= budgetDefini) {
            couleurBarre = "#dc3545";
        } else if (pourcentageBudget >= 75) {
            couleurBarre = "#ff9800";
        }
    }
%>
<!DOCTYPE html>
<html>
<head>
    <title>Tableau de Bord - Gestion des Dépenses</title>
</head>
<body style="font-family: Arial, sans-serif; margin: 30px; background-color: #f8f9fa; color: #333;">

    <div style="display: flex; justify-content: space-between; align-items: center; border-bottom: 2px solid #333; padding-bottom: 10px; background: white; padding: 10px 20px; border-radius: 8px; box-shadow: 0 2px 4px rgba(0,0,0,0.05);">
        <h2>Bienvenue, <%= user.getNomAffichage() %> 👋</h2>
        <div>
            <span>Devise : <strong><%= user.getDevise() %></strong></span> |
            <a href="deconnexion" style="color: red; text-decoration: none; font-weight: bold;">Déconnexion</a>
        </div>
    </div>

    <div style="margin-top: 20px; background: white; padding: 20px; border-radius: 8px; border: 1px solid #ddd; box-shadow: 0 2px 4px rgba(0,0,0,0.05); display: flex; align-items: center; justify-content: space-between; flex-wrap: wrap; gap: 20px;">

        <div>
            <h4 style="margin: 0 0 10px 0; color: #555;">🎯 Définir mon budget mensuel</h4>
            <form action="update-budget" method="post" style="display: flex; align-items: center;">
                <input type="number" step="0.01" name="budget" value="<%= budgetDefini %>" required
                       style="padding: 8px; width: 140px; border: 1px solid #ccc; border-radius: 4px; margin-right: 10px; font-weight: bold;" />
                <button type="submit" style="padding: 8px 15px; background-color: #6c757d; color: white; border: none; border-radius: 4px; cursor: pointer; font-weight: bold;">
                    Définir
                </button>
            </form>
        </div>

        <div style="flex: 1; min-width: 280px;">
            <div style="display: flex; justify-content: space-between; font-weight: bold; margin-bottom: 5px; font-size: 0.95em;">
                <span>État de la consommation :</span>
                <span><%= String.format("%.1f", (budgetDefini > 0 ? (totalDepenses/budgetDefini)*100 : 0.0)) %>%</span>
            </div>
            <div style="width: 100%; background-color: #e9ecef; border-radius: 10px; height: 20px; overflow: hidden; border: 1px solid #ccc;">
                <div style="width: <%= pourcentageBudget %>%; background-color: <%= couleurBarre %>; height: 100%; transition: width 0.5s ease;"></div>
            </div>

            <% if (budgetDefini > 0 && totalDepenses >= budgetDefini) { %>
                <p style="color: #dc3545; font-weight: bold; margin: 5px 0 0 0; font-size: 0.85em;">⚠️ Attention ! Vous avez dépassé votre budget mensuel !</p>
            <% } %>
        </div>
    </div>

    <div style="display: flex; gap: 20px; margin-top: 20px;">

        <div style="flex: 1; background: white; padding: 20px; border-radius: 8px; border: 1px solid #ddd; box-shadow: 0 2px 4px rgba(0,0,0,0.05);">
            <h3 style="margin-top: 0; color: #007bff;">📁 Gestion des Catégories</h3>
            <form action="categories" method="post" style="margin-bottom: 20px;">
                <input type="text" name="nomCategorie" placeholder="Ex: Alimentation..." required
                       style="padding: 8px; width: 65%; border: 1px solid #ccc; border-radius: 4px; margin-right: 5px;"/>
                <button type="submit" style="padding: 8px 15px; background-color: #28a745; color: white; border: none; border-radius: 4px; cursor: pointer; font-weight: bold;">Ajouter</button>
            </form>
            <h4 style="margin-bottom: 10px;">Mes catégories :</h4>
            <ul style="padding-left: 20px; margin: 0;">
                <% if (listeCategories.isEmpty()) { %>
                    <li style="color: #666; font-style: italic;">Aucune catégorie.</li>
                <% } else {
                    for (Categorie c : listeCategories) { %>
                        <li style="margin-bottom: 5px; font-weight: bold;"><%= c.getNom() %></li>
                <%   }
                   } %>
            </ul>
        </div>

        <div style="flex: 2; background: white; padding: 20px; border-radius: 8px; border: 1px solid #ddd; box-shadow: 0 2px 4px rgba(0,0,0,0.05);">
            <h3 id="formTitle" style="margin-top: 0; color: #007bff;">💸 Ajouter une Dépense</h3>
            <% if (listeCategories.isEmpty()) { %>
                <p style="color: #dc3545; font-weight: bold; font-style: italic;">Créez d'abord une catégorie.</p>
            <% } else { %>
                <form id="formDepense" action="depenses" method="post" style="display: flex; flex-wrap: wrap; gap: 10px; align-items: center;">
                    <input type="hidden" id="idDepense" name="idDepense" value="" />
                    <input type="number" step="0.01" id="montant" name="montant" placeholder="Montant" required style="padding: 8px; width: 110px; border: 1px solid #ccc; border-radius: 4px;" />
                    <input type="text" id="description" name="description" placeholder="Description" style="padding: 8px; width: 180px; border: 1px solid #ccc; border-radius: 4px;" />
                    <input type="date" id="date" name="date" required style="padding: 8px; border: 1px solid #ccc; border-radius: 4px;" />
                    <select id="categorieId" name="categorieId" required style="padding: 8px; border: 1px solid #ccc; border-radius: 4px; background: white;">
                        <% for (Categorie c : listeCategories) { %>
                            <option value="<%= c.getId() %>"><%= c.getNom() %></option>
                        <% } %>
                    </select>
                    <button type="submit" id="btnSubmit" style="padding: 8px 15px; background-color: #007bff; color: white; border: none; border-radius: 4px; cursor: pointer; font-weight: bold;">Enregistrer</button>
                    <button type="button" id="btnAnnuler" onclick="annulerModification()" style="display: none; padding: 8px 15px; background-color: #6c757d; color: white; border: none; border-radius: 4px; cursor: pointer; font-weight: bold;">Annuler</button>
                </form>
            <% } %>
        </div>
    </div>

    <div style="margin-top: 30px; background: white; padding: 20px; border-radius: 8px; border: 1px solid #ddd; box-shadow: 0 2px 4px rgba(0,0,0,0.05);">
        <div style="display: flex; justify-content: space-between; align-items: center; margin-bottom: 15px; border-bottom: 1px solid #eee; padding-bottom: 10px;">
            <h3 style="margin: 0;">📊 Mon résumé financier (Historique)</h3>
            <span style="font-size: 1.1em; font-weight: bold; background: #e2e3e5; padding: 6px 16px; border-radius: 20px; color: #1c1f23;">
                Total affiché : <%= totalDepenses %> <%= user.getDevise() %>
            </span>
        </div>

        <form action="dashboard.jsp" method="get" style="display: flex; gap: 10px; margin-bottom: 20px; background: #f1f3f5; padding: 10px; border-radius: 6px; align-items: center;">
            <span style="font-weight: bold; color: #555;">🔍 Filtrer par :</span>
            <select name="filtreCategorie" style="padding: 6px; border: 1px solid #ccc; border-radius: 4px;">
                <option value="">-- Toutes les catégories --</option>
                <% for (Categorie c : listeCategories) { %>
                    <option value="<%= c.getId() %>" <%= (selCategorieId != null && selCategorieId.equals(c.getId())) ? "selected" : "" %>><%= c.getNom() %></option>
                <% } %>
            </select>
            <select name="filtreMois" style="padding: 6px; border: 1px solid #ccc; border-radius: 4px;">
                <option value="">-- Tous les mois --</option>
                <option value="1" <%= (selMois != null && selMois == 1) ? "selected" : "" %>>Janvier</option>
                <option value="2" <%= (selMois != null && selMois == 2) ? "selected" : "" %>>Février</option>
                <option value="3" <%= (selMois != null && selMois == 3) ? "selected" : "" %>>Mars</option>
                <option value="4" <%= (selMois != null && selMois == 4) ? "selected" : "" %>>Avril</option>
                <option value="5" <%= (selMois != null && selMois == 5) ? "selected" : "" %>>Mai</option>
                <option value="6" <%= (selMois != null && selMois == 6) ? "selected" : "" %>>Juin</option>
                <option value="7" <%= (selMois != null && selMois == 7) ? "selected" : "" %>>Juillet</option>
                <option value="8" <%= (selMois != null && selMois == 8) ? "selected" : "" %>>Août</option>
                <option value="9" <%= (selMois != null && selMois == 9) ? "selected" : "" %>>Septembre</option>
                <option value="10" <%= (selMois != null && selMois == 10) ? "selected" : "" %>>Octobre</option>
                <option value="11" <%= (selMois != null && selMois == 11) ? "selected" : "" %>>Novembre</option>
                <option value="12" <%= (selMois != null && selMois == 12) ? "selected" : "" %>>Décembre</option>
            </select>
            <select name="filtreAnnee" style="padding: 6px; border: 1px solid #ccc; border-radius: 4px;">
                <option value="">-- Toutes les années --</option>
                <option value="2025" <%= (selAnnee != null && selAnnee == 2025) ? "selected" : "" %>>2025</option>
                <option value="2026" <%= (selAnnee != null && selAnnee == 2026) ? "selected" : "" %>>2026</option>
            </select>
            <button type="submit" style="padding: 6px 15px; background-color: #6c757d; color: white; border: none; border-radius: 4px; cursor: pointer; font-weight: bold;">Appliquer</button>
            <a href="dashboard.jsp" style="text-decoration: none; color: #007bff; font-size: 0.9em; margin-left: 5px;">Réinitialiser</a>
        </form>

        <table style="width: 100%; border-collapse: collapse; text-align: left;">
            <thead>
                <tr style="background-color: #f1f3f5; border-bottom: 2px solid #dee2e6;">
                    <th style="padding: 12px; color: #555;">Date</th>
                    <th style="padding: 12px; color: #555;">Catégorie</th>
                    <th style="padding: 12px; color: #555;">Description</th>
                    <th style="padding: 12px; text-align: right; color: #555;">Montant</th>
                    <th style="padding: 12px; text-align: center; color: #555; width: 100px;">Actions</th>
                </tr>
            </thead>
            <tbody>
                <% if (listeDepenses == null || listeDepenses.isEmpty()) { %>
                    <tr><td colspan="5" style="padding: 20px; text-align: center; color: #777; font-style: italic;">Aucune dépense.</td></tr>
                <% } else {
                    for (Depense d : listeDepenses) { %>
                        <tr style="border-bottom: 1px solid #dee2e6;">
                            <td style="padding: 12px;"><%= d.getDate() %></td>
                            <td style="padding: 12px;"><span style="background: #e7f5ff; color: #0d6efd; padding: 4px 8px; border-radius: 4px; font-size: 0.85em; font-weight: bold;"><%= d.getCategorie().getNom() %></span></td>
                            <td style="padding: 12px; color: #555;"><%= (d.getDescription() != null && !d.getDescription().trim().isEmpty()) ? d.getDescription() : "-" %></td>
                            <td style="padding: 12px; text-align: right; font-weight: bold; color: #dc3545;">-<%= d.getMontant() %> <%= user.getDevise() %></td>
                            <td style="padding: 12px; text-align: center;">
                                <a href="javascript:void(0);" onclick="preparerModification('<%= d.getId() %>', '<%= d.getMontant() %>', '<%= d.getDescription() != null ? d.getDescription() : "" %>', '<%= d.getDate() %>', '<%= d.getCategorie().getId() %>')" style="color: #ffc107; text-decoration: none; font-weight: bold; font-size: 1.1em; margin-right: 10px;">✏️</a>
                                <a href="supprimer-depense?id=<%= d.getId() %>" onclick="return confirm('Supprimer ?');" style="color: #dc3545; text-decoration: none; font-weight: bold; font-size: 1.1em;">🗑️</a>
                            </td>
                        </tr>
                <%   }
                   } %>
            </tbody>
        </table>
    </div>

    <script>
        function preparerModification(id, montant, description, date, categorieId) {
            document.getElementById('idDepense').value = id;
            document.getElementById('montant').value = montant;
            document.getElementById('description').value = description;
            document.getElementById('date').value = date;
            document.getElementById('categorieId').value = categorieId;
            document.getElementById('formTitle').innerText = "✏️ Modifier la Dépense";
            document.getElementById('formTitle').style.color = "#ffc107";
            document.getElementById('btnSubmit').innerText = "Mettre à jour";
            document.getElementById('btnSubmit').style.backgroundColor = "#ffc107";
            document.getElementById('btnAnnuler').style.display = "inline-block";
        }
        function annulerModification() {
            document.getElementById('formDepense').reset();
            document.getElementById('idDepense').value = "";
            document.getElementById('formTitle').innerText = "💸 Ajouter une Dépense";
            document.getElementById('formTitle').style.color = "#007bff";
            document.getElementById('btnSubmit').innerText = "Enregistrer";
            document.getElementById('btnSubmit').style.backgroundColor = "#007bff";
            document.getElementById('btnAnnuler').style.display = "none";
        }
    </script>
</body>
</html>