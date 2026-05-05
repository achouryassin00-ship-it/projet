package com.jee.projet.web;

import com.jee.projet.dao.PatientDAO;
import com.jee.projet.exception.BusinessException;
import com.jee.projet.model.Patient;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/patient")
public class PatientServlet extends HttpServlet {

    private final PatientDAO dao = new PatientDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        resp.setCharacterEncoding("UTF-8");

        String action = req.getParameter("action");
        if ("delete".equals(action)) {
            supprimerPatient(req, resp);
            return;
        }

        afficherListe(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        req.setCharacterEncoding("UTF-8");
        resp.setCharacterEncoding("UTF-8");

        String action = req.getParameter("action");
        if ("delete".equals(action)) {
            supprimerPatient(req, resp);
            return;
        }

        Patient p = new Patient();
        p.setNom(req.getParameter("nom"));
        p.setPrenom(req.getParameter("prenom"));
        p.setEmail(req.getParameter("email"));
        p.setTelephone(req.getParameter("telephone"));
        p.setDateNaissance(req.getParameter("dateNaissance"));

        try {
            dao.ajouter(p);
            resp.sendRedirect(req.getContextPath() + "/patient");
        } catch (BusinessException e) {
            req.setAttribute("error", e.getMessage());
            req.setAttribute("patientForm", p);
            req.getRequestDispatcher("/ajouterPatient.jsp").forward(req, resp);
        }
    }

    private void supprimerPatient(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        try {
            int id = Integer.parseInt(req.getParameter("id"));
            dao.supprimer(id);
            resp.sendRedirect(req.getContextPath() + "/patient");
        } catch (NumberFormatException e) {
            req.setAttribute("error", "Identifiant patient invalide.");
            afficherListe(req, resp);
        } catch (BusinessException e) {
            req.setAttribute("error", e.getMessage());
            afficherListe(req, resp);
        }
    }

    private void afficherListe(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        resp.setCharacterEncoding("UTF-8");
        req.setAttribute("liste", dao.liste());
        req.getRequestDispatcher("/WEB-INF/patients.jsp").forward(req, resp);
    }
}
