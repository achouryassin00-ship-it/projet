<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List,com.jee.projet.model.Patient" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Liste des Patients</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 20px; }
        table { border-collapse: collapse; width: 100%; }
        th, td { border: 1px solid black; padding: 10px; text-align: left; }
        th { background-color: #4CAF50; color: white; }
        tr:nth-child(even) { background-color: #f2f2f2; }
        .btn { padding: 8px 12px; margin: 2px; border: none; border-radius: 4px; cursor: pointer; }
        .btn-delete { background-color: #f44336; color: white; }
        .btn-delete:hover { background-color: #da190b; }
        .nav-link {
            display: inline-block;
            margin: 20px 5px;
            padding: 10px 15px;
            background-color: #4CAF50;
            color: white;
            text-decoration: none;
            border-radius: 5px;
        }
        .nav-link:hover { background-color: #45a049; }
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
<h2>Liste des Patients</h2>

<%
List<Patient> list = (List<Patient>) request.getAttribute("liste");
String error = (String) request.getAttribute("error");
String contextPath = request.getContextPath();
if (error != null) {
%>
    <div class="alert-error"><strong><%= error %></strong></div>
<%
}

if (list == null || list.isEmpty()) {
%>
    <p style="color: red;"><strong>Aucun patient trouve.</strong></p>
<%
} else {
%>
<table>
    <tr>
        <th>ID</th><th>Nom</th><th>Prenom</th><th>Email</th><th>Tel</th><th>Date Naissance</th><th>Actions</th>
    </tr>
<%
for (Patient p : list) {
%>
    <tr>
        <td><%= p.getId() %></td>
        <td><%= p.getNom() %></td>
        <td><%= p.getPrenom() %></td>
        <td><%= p.getEmail() %></td>
        <td><%= p.getTelephone() %></td>
        <td><%= p.getDateNaissance() %></td>
        <td>
            <form method="post" action="<%= contextPath %>/patient" class="inline-form" onsubmit="return confirm('Etes-vous sur de vouloir supprimer ce patient ?');">
                <input type="hidden" name="action" value="delete">
                <input type="hidden" name="id" value="<%= p.getId() %>">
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
<a href="<%= contextPath %>/ajouterPatient.jsp" class="nav-link">Ajouter Patient</a>
<a href="<%= contextPath %>/index.jsp" class="nav-link">Retour Accueil</a>
</body>
</html>
