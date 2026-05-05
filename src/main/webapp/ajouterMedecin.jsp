<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Ajouter Medecin</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 20px; }
        form { background-color: #f9f9f9; padding: 20px; border: 1px solid #ddd; width: 400px; }
        label { display: block; margin-top: 10px; font-weight: bold; }
        input, select { padding: 8px; width: 100%; box-sizing: border-box; margin-top: 5px; }
        button { padding: 10px 20px; background-color: #008CBA; color: white; border: none; cursor: pointer; margin-top: 20px; }
        button:hover { background-color: #007399; }
        a { margin-top: 20px; display: inline-block; }
    </style>
</head>
<body>
<%
String contextPath = request.getContextPath();
%>

<h1>Ajouter un Medecin</h1>

<form method="post" action="<%= contextPath %>/medecin">
    <label for="nom">Nom:</label>
    <input type="text" id="nom" name="nom" required>

    <label for="prenom">Prenom:</label>
    <input type="text" id="prenom" name="prenom" required>

    <label for="specialite">Specialite:</label>
    <select id="specialite" name="specialite" required>
        <option value="">-- Selectionner --</option>
        <option value="Cardiologie">Cardiologie</option>
        <option value="Dermatologie">Dermatologie</option>
        <option value="Neurologie">Neurologie</option>
        <option value="Pediatrie">Pediatrie</option>
        <option value="Generaliste">Generaliste</option>
        <option value="Orthopedie">Orthopedie</option>
    </select>

    <label for="email">Email:</label>
    <input type="email" id="email" name="email" required>

    <button type="submit">Ajouter Medecin</button>
</form>

<br>
<a href="<%= contextPath %>/medecin">Voir la liste des medecins</a>
</body>
</html>
