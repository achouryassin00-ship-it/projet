<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List,com.jee.projet.model.Medecin" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Liste des Medecins</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 20px; }
        table { border-collapse: collapse; width: 100%; }
        th, td { border: 1px solid black; padding: 10px; text-align: left; }
        th { background-color: #008CBA; color: white; }
        tr:nth-child(even) { background-color: #f2f2f2; }
        .btn { padding: 8px 12px; border: none; border-radius: 4px; cursor: pointer; }
        .btn-delete { background-color: #f44336; color: white; }
        .btn-delete:hover { background-color: #da190b; }
        .nav-link {
            display: inline-block;
            margin: 20px 5px;
            padding: 10px 15px;
            background-color: #008CBA;
            color: white;
            text-decoration: none;
            border-radius: 5px;
        }
        .nav-link:hover { background-color: #007399; }
        .alert-error {
            padding: 12px;
            margin: 15px 0;
            background: #fde7e7;
            color: #a12622;
            border: 1px solid #f5c2c0;
            border-radius: 6px;
        }
        .inline-form { display: inline; margin: 0; }
    </style>
</head>
<body>
<h2>Liste des Medecins</h2>

<%
List<Medecin> list = (List<Medecin>) request.getAttribute("liste");
String error = (String) request.getAttribute("error");
String contextPath = request.getContextPath();
if (error != null) {
%>
    <div class="alert-error"><strong><%= error %></strong></div>
<%
}

if (list == null || list.isEmpty()) {
%>
    <p style="color: red;"><strong>Aucun medecin trouve.</strong></p>
<%
} else {
%>
<table>
    <tr>
        <th>ID</th><th>Nom</th><th>Prenom</th><th>Specialite</th><th>Email</th><th>Actions</th>
    </tr>
<%
for (Medecin m : list) {
%>
    <tr>
        <td><%= m.getId() %></td>
        <td><%= m.getNom() %></td>
        <td><%= m.getPrenom() %></td>
        <td><%= m.getSpecialite() %></td>
        <td><%= m.getEmail() %></td>
        <td>
            <form method="post" action="<%= contextPath %>/medecin" class="inline-form" onsubmit="return confirm('Etes-vous sur de vouloir supprimer ce medecin ?');">
                <input type="hidden" name="action" value="delete">
                <input type="hidden" name="id" value="<%= m.getId() %>">
                <button type="submit" class="btn btn-delete">Supprimer</button>
            </form>
        </td>
    </tr>
<%
}
%>
</table>
<%
}
%>

<br>
<a href="<%= contextPath %>/ajouterMedecin.jsp" class="nav-link">Ajouter un Medecin</a>
<a href="<%= contextPath %>/index.jsp" class="nav-link">Retour Accueil</a>
</body>
</html>
