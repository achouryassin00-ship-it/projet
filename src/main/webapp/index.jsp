<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Gestion Cabinet Medical - Accueil</title>
    <style>
        * { margin: 0; padding: 0; }
        body {
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            min-height: 100vh;
            display: flex;
            justify-content: center;
            align-items: center;
        }
        .container {
            text-align: center;
            background: white;
            padding: 40px;
            border-radius: 10px;
            box-shadow: 0 10px 30px rgba(0,0,0,0.3);
            max-width: 800px;
        }
        h1 { color: #333; margin-bottom: 10px; font-size: 2.5em; }
        p { color: #666; margin-bottom: 40px; font-size: 1.1em; }
        .modules {
            display: grid;
            grid-template-columns: repeat(3, 1fr);
            gap: 20px;
            margin-bottom: 30px;
        }
        .module {
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            padding: 30px;
            border-radius: 10px;
            color: white;
            transition: transform 0.3s;
        }
        .module:hover {
            transform: translateY(-5px);
            box-shadow: 0 10px 25px rgba(0,0,0,0.2);
        }
        .module h2 { margin-bottom: 15px; font-size: 1.5em; }
        .module a {
            display: inline-block;
            margin: 5px;
            padding: 10px 15px;
            background: white;
            color: #667eea;
            text-decoration: none;
            border-radius: 5px;
            font-weight: bold;
            transition: 0.3s;
        }
        .module a:hover {
            background: #f0f0f0;
            transform: scale(1.05);
        }
        .footer {
            margin-top: 30px;
            color: #999;
            font-size: 0.9em;
        }
    </style>
</head>
<body>

<div class="container">
    <h1>Gestion Cabinet Medical</h1>
    <p>Systeme d'information complet JEE</p>

    <div class="modules">
        <div class="module" style="background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);">
            <h2>Patients</h2>
            <a href="<%= request.getContextPath() %>/patient">Voir Liste</a>
            <a href="<%= request.getContextPath() %>/ajouterPatient.jsp">Ajouter</a>
        </div>

        <div class="module" style="background: linear-gradient(135deg, #f093fb 0%, #f5576c 100%);">
            <h2>Medecins</h2>
            <a href="<%= request.getContextPath() %>/medecin">Voir Liste</a>
            <a href="<%= request.getContextPath() %>/ajouterMedecin.jsp">Ajouter</a>
        </div>

        <div class="module" style="background: linear-gradient(135deg, #4facfe 0%, #00f2fe 100%);">
            <h2>Rendez-vous</h2>
            <a href="<%= request.getContextPath() %>/rendezvous">Gerer</a>
        </div>
    </div>

    <div class="footer">
        <p>Version 1.0 - Cabinet Medical System</p>
    </div>
</div>

</body>
</html>
