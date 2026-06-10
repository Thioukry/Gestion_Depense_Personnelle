<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Gestion des Dépenses - Inscription</title>
</head>
<body style="font-family: Arial, sans-serif; background-color: #f4f4f9; margin: 0; padding: 0;">

    <div style="max-width: 400px; margin: 60px auto; background: white; padding: 30px; border-radius: 8px; box-shadow: 0 4px 15px rgba(0,0,0,0.1); text-align: center;">
        <h2 style="color: #333; margin-bottom: 20px;">Créer un compte</h2>

        <% if (request.getAttribute("erreur") != null) { %>
            <div style="color: white; background-color: #e74c3c; padding: 10px; border-radius: 5px; margin-bottom: 15px; font-size: 14px;">
                <%= request.getAttribute("erreur") %>
            </div>
        <% } %>

        <form action="inscription" method="POST" style="text-align: left;">
            <div style="margin-bottom: 15px;">
                <label style="font-weight: bold; color: #555;">Nom complet :</label>
                <input type="text" name="nom" required style="width: 100%; padding: 10px; margin-top: 5px; border: 1px solid #ccc; border-radius: 4px; box-sizing: border-box;"/>
            </div>
            <div style="margin-bottom: 15px;">
                <label style="font-weight: bold; color: #555;">Email :</label>
                <input type="email" name="email" required style="width: 100%; padding: 10px; margin-top: 5px; border: 1px solid #ccc; border-radius: 4px; box-sizing: border-box;"/>
            </div>
            <div style="margin-bottom: 15px;">
                <label style="font-weight: bold; color: #555;">Mot de passe :</label>
                <input type="password" name="password" required style="width: 100%; padding: 10px; margin-top: 5px; border: 1px solid #ccc; border-radius: 4px; box-sizing: border-box;"/>
            </div>
            <div style="margin-bottom: 20px;">
                <label style="font-weight: bold; color: #555;">Devise par défaut :</label>
                <select name="devise" style="width: 100%; padding: 10px; margin-top: 5px; border: 1px solid #ccc; border-radius: 4px; box-sizing: border-box;">
                    <option value="CFA">FCFA (CFA)</option>
                    <option value="EUR">Euro (€)</option>
                    <option value="USD">Dollar ($)</option>
                </select>
            </div>
            <button type="submit" style="width: 100%; padding: 12px; background-color: #2ecc71; color: white; border: none; border-radius: 4px; font-size: 16px; cursor: pointer; font-weight: bold;">
                S'inscrire
            </button>
        </form>

        <p style="margin-top: 20px; font-size: 14px; color: #666;">
            Déjà inscrit ? <a href="index.jsp" style="color: #2ecc71; text-decoration: none; font-weight: bold;">Connectez-vous</a>
        </p>
    </div>

</body>
</html>