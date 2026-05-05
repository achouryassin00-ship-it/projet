<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="com.jee.projet.model.Patient" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Ajouter Patient</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 20px; }
        form { background-color: #f9f9f9; padding: 20px; border: 1px solid #ddd; width: 400px; }
        label { display: block; margin-top: 10px; font-weight: bold; }
        input { padding: 8px; width: 100%; box-sizing: border-box; margin-top: 5px; }
        button { padding: 10px 20px; background-color: #4CAF50; color: white; border: none; cursor: pointer; margin-top: 20px; }
        button:hover { background-color: #45a049; }
        a { margin-top: 20px; display: inline-block; }
        .alert-error {
            width: 400px;
            padding: 12px;
            margin-bottom: 15px;
            background: #fde7e7;
            color: #a12622;
            border: 1px solid #f5c2c0;
            border-radius: 6px;
        }
    </style>
</head>
<body>
<%
Patient patientForm = (Patient) request.getAttribute("patientForm");
String error = (String) request.getAttribute("error");
String contextPath = request.getContextPath();
%>

<h1>Ajouter un Patient</h1>

<% if (error != null) { %>
    <div class="alert-error"><strong><%= error %></strong></div>
<% } %>

<form method="post" action="<%= contextPath %>/patient">
    <label for="nom">Nom:</label>
    <input type="text" id="nom" name="nom" value="<%= patientForm != null && patientForm.getNom() != null ? patientForm.getNom() : "" %>" required>

    <label for="prenom">Prenom:</label>
    <input type="text" id="prenom" name="prenom" value="<%= patientForm != null && patientForm.getPrenom() != null ? patientForm.getPrenom() : "" %>" required>

    <label for="email">Email:</label>
    <input type="email" id="email" name="email" value="<%= patientForm != null && patientForm.getEmail() != null ? patientForm.getEmail() : "" %>" required>

    <label for="telephone">Telephone:</label>
    <input type="text" id="telephone" name="telephone" value="<%= patientForm != null && patientForm.getTelephone() != null ? patientForm.getTelephone() : "" %>" required>

    <label for="dateNaissance">Date Naissance:</label>
    <input type="date" id="dateNaissance" name="dateNaissance" value="<%= patientForm != null && patientForm.getDateNaissance() != null ? patientForm.getDateNaissance() : "" %>" required>

    <button type="submit">Ajouter Patient</button>
</form>

<br>
<a href="<%= contextPath %>/patient">Voir la liste des patients</a>
</body>
</html>
