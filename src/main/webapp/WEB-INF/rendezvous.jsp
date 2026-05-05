<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List,com.jee.projet.model.Rendezvous,com.jee.projet.model.Patient,com.jee.projet.model.Medecin" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Gestion des Rendez-vous</title>

    <style>
        body { font-family: Arial, sans-serif; margin: 20px; }

        table { border-collapse: collapse; width: 100%; }

        th, td {
            border: 1px solid black;
            padding: 10px;
            text-align: left;
        }

        /* 🎨 COULEUR PRINCIPALE RDV (turquoise) */
        th {
            background-color: #17a2b8;
            color: white;
        }

        tr:nth-child(even) { background-color: #f2f2f2; }

        .btn {
            padding: 8px 12px;
            border: none;
            border-radius: 4px;
            cursor: pointer;
        }

        .btn-delete {
            background-color: #f44336;
            color: white;
        }

        .btn-delete:hover {
            background-color: #da190b;
        }

        .nav-link {
            display: inline-block;
            margin: 20px 5px;
            padding: 10px 15px;
            background-color: #17a2b8;
            color: white;
            text-decoration: none;
            border-radius: 5px;
        }

        .nav-link:hover {
            background-color: #138496;
        }

        .alert-error {
            padding: 12px;
            margin: 15px 0;
            background: #fde7e7;
            color: #a12622;
            border: 1px solid #f5c2c0;
            border-radius: 6px;
        }

        .inline-form { display: inline; margin: 0; }

        form {
            margin-bottom: 20px;
        }

        input, select {
            padding: 6px;
            margin: 5px;
        }

        .btn-add {
            background-color: #17a2b8;
            color: white;
        }

        .btn-add:hover {
            background-color: #138496;
        }
    </style>
</head>

<body>

<h2>Gestion des Rendez-vous</h2>

<%
    List<Rendezvous> list = (List<Rendezvous>) request.getAttribute("liste");
    List<Patient> patients = (List<Patient>) request.getAttribute("patients");
    List<Medecin> medecins = (List<Medecin>) request.getAttribute("medecins");
    String error = (String) request.getAttribute("error");
    String contextPath = request.getContextPath();

    if (error != null) {
%>
<div class="alert-error"><strong><%= error %></strong></div>
<%
    }
%>

<!-- ✅ FORMULAIRE AJOUT -->
<form method="post" action="<%= contextPath %>/rendezvous">

    <input type="hidden" name="action" value="add">

    Patient:
    <select name="patientId" required>
        <%
            if (patients != null) {
                for (Patient p : patients) {
        %>
        <option value="<%= p.getId() %>">
            <%= p.getNom() %> <%= p.getPrenom() %>
        </option>
        <%
                }
            }
        %>
    </select>

    Médecin:
    <select name="medecinId" required>
        <%
            if (medecins != null) {
                for (Medecin m : medecins) {
        %>
        <option value="<%= m.getId() %>">
            Dr. <%= m.getNom() %>
        </option>
        <%
                }
            }
        %>
    </select>

    Date:
    <input type="datetime-local" name="dateRendezVous" required>

    Motif:
    <input type="text" name="motif" required>

    <button type="submit" class="btn btn-add">Ajouter</button>
</form>

<!-- ✅ TABLE -->
<%
    if (list == null || list.isEmpty()) {
%>
<p style="color:red;"><strong>Aucun rendez-vous trouvé.</strong></p>
<%
} else {
%>

<table>
    <tr>
        <th>ID</th>
        <th>Patient</th>
        <th>Médecin</th>
        <th>Date</th>
        <th>Motif</th>
        <th>Statut</th>
        <th>Actions</th>
    </tr>

    <%
        for (Rendezvous r : list) {
    %>
    <tr>
        <td><%= r.getId() %></td>
        <td><%= r.getPatientId() %></td>
        <td><%= r.getMedecinId() %></td>
        <td><%= r.getDateRendezVous() %></td>
        <td><%= r.getMotif() %></td>
        <td><%= r.getStatut() %></td>
        <td>
            <form method="get"
                  action="<%= contextPath %>/rendezvous"
                  class="inline-form"
                  onsubmit="return confirm('Supprimer ce rendez-vous ?');">

                <input type="hidden" name="action" value="delete">
                <input type="hidden" name="id" value="<%= r.getId() %>">

                <button type="submit" class="btn btn-delete">
                    Supprimer
                </button>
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

<a href="<%= contextPath %>/index.jsp" class="nav-link">
    Retour Accueil
</a>

</body>
</html>