package com.jee.projet.web;

import com.jee.projet.dao.MedecinDAO;
import com.jee.projet.exception.BusinessException;
import com.jee.projet.model.Medecin;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.logging.Logger;

@WebServlet("/medecin")
public class MedecinServlet extends HttpServlet {
    private static final Logger logger = Logger.getLogger(MedecinServlet.class.getName());
    private MedecinDAO dao;

    @Override
    public void init() throws ServletException {
        super.init();
        this.dao = new MedecinDAO();
        logger.info("MedecinServlet initialise.");
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        resp.setCharacterEncoding("UTF-8");

        String action = req.getParameter("action");
        if ("delete".equals(action)) {
            supprimerMedecin(req, resp);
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
            supprimerMedecin(req, resp);
            return;
        }

        Medecin m = new Medecin();
        m.setNom(req.getParameter("nom"));
        m.setPrenom(req.getParameter("prenom"));
        m.setSpecialite(req.getParameter("specialite"));
        m.setEmail(req.getParameter("email"));

        logger.info("Ajout d'un medecin: " + m.getNom() + " " + m.getPrenom());
        dao.ajouter(m);
        resp.sendRedirect(req.getContextPath() + "/medecin");
    }

    private void supprimerMedecin(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        try {
            int id = Integer.parseInt(req.getParameter("id"));
            dao.supprimer(id);
            resp.sendRedirect(req.getContextPath() + "/medecin");
        } catch (NumberFormatException e) {
            req.setAttribute("error", "Identifiant medecin invalide.");
            afficherListe(req, resp);
        } catch (BusinessException e) {
            req.setAttribute("error", e.getMessage());
            afficherListe(req, resp);
        }
    }

    private void afficherListe(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        logger.info("Chargement de la liste des medecins");
        resp.setCharacterEncoding("UTF-8");
        req.setAttribute("liste", dao.liste());
        req.getRequestDispatcher("/WEB-INF/medecins.jsp").forward(req, resp);
    }
}
