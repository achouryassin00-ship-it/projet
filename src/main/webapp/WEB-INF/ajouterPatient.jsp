<%@ page contentType="text/html;charset=UTF-8" %>
<html>
<head>
    <title>Ajouter Patient</title>
</head>
<body>

<h2>Ajouter Patient</h2>

<form method="post" action="patient">

Nom: <input type="text" name="nom"><br><br>
Prenom: <input type="text" name="prenom"><br><br>
Email: <input type="text" name="email"><br><br>
Telephone: <input type="text" name="telephone"><br><br>
Date Naissance: <input type="date" name="dateNaissance"><br><br>

<input type="submit" value="Ajouter">

</form>

<br>
<a href="patient">Voir la liste</a>

</body>
</html>

