<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Gestion des Dépenses - Connexion</title>
</head>
<body style="font-family: Arial, sans-serif; background-color: #f4f4f9; margin: 0; padding: 0;">

    <div style="max-width: 400px; margin: 80px auto; background: white; padding: 30px; border-radius: 8px; box-shadow: 0 4px 15px rgba(0,0,0,0.1); text-align: center;">
        <h2 style="color: #333; margin-bottom: 20px;">Connexion</h2>

        <%-- Zone d'affichage des erreurs si la connexion échoue --%>
        <% if (request.getAttribute("erreur") != null) { %>
            <div style="color: white; background-color: #e74c3c; padding: 10px; border-radius: 5px; margin-bottom: 15px; font-size: 14px;">
                <%= request.getAttribute("erreur") %>
            </div>
        <% } %>

        <form action="connexion" method="POST" style="text-align: left;">
            <div style="margin-bottom: 15px;">
                <label style="font-weight: bold; color: #555;">Email :</label>
                <input type="email" name="email" required style="width: 100%; padding: 10px; margin-top: 5px; border: 1px solid #ccc; border-radius: 4px; box-sizing: border-box;"/>
            </div>
            <div style="margin-bottom: 20px;">
                <label style="font-weight: bold; color: #555;">Mot de passe :</label>
                <input type="password" name="password" required style="width: 100%; padding: 10px; margin-top: 5px; border: 1px solid #ccc; border-radius: 4px; box-sizing: border-box;"/>
            </div>
            <button type="submit" style="width: 100%; padding: 12px; background-color: #3498db; color: white; border: none; border-radius: 4px; font-size: 16px; cursor: pointer; font-weight: bold;">
                Se connecter
            </button>
        </form>

        <p style="margin-top: 20px; font-size: 14px; color: #666;">
            Pas encore de compte ? <a href="inscription.jsp" style="color: #3498db; text-decoration: none; font-weight: bold;">Inscrivez-vous ici</a>
        </p>
    </div>

</body>
</html>