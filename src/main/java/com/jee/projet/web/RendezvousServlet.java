package com.jee.projet.web;

import com.jee.projet.dao.MedecinDAO;
import com.jee.projet.dao.PatientDAO;
import com.jee.projet.dao.RendezvousDAO;
import com.jee.projet.exception.BusinessException;
import com.jee.projet.model.Rendezvous;
import com.jee.projet.rmi.RmiNotificationService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.logging.Logger;

@WebServlet("/rendezvous")
public class RendezvousServlet extends HttpServlet {
    private static final Logger logger = Logger.getLogger(RendezvousServlet.class.getName());
    private RendezvousDAO dao;
    private PatientDAO patientDAO;
    private MedecinDAO medecinDAO;

    @Override
    public void init() throws ServletException {
        super.init();
        this.dao = new RendezvousDAO();
        this.patientDAO = new PatientDAO();
        this.medecinDAO = new MedecinDAO();
        logger.info("RendezvousServlet initialise.");
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String action = req.getParameter("action");

        if (action != null && action.equals("delete")) {
            try {
                int id = Integer.parseInt(req.getParameter("id"));

                System.out.println("SUPPRIMER RDV ID = " + id); // DEBUG

                dao.supprimer(id);
                RmiNotificationService.notifyClients("Rendez-vous supprime ! ID=" + id);

            } catch (Exception e) {
                e.printStackTrace();
            }

            resp.sendRedirect("rendezvous");
            return;
        }

        req.setAttribute("liste", dao.liste());
        req.setAttribute("patients", new PatientDAO().liste());
        req.setAttribute("medecins", new MedecinDAO().liste());

        req.getRequestDispatcher("/WEB-INF/rendezvous.jsp")
                .forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        req.setCharacterEncoding("UTF-8");

        String action = req.getParameter("action");
        if ("delete".equals(action)) {
            supprimerRendezvous(req, resp);
            return;
        }

        if ("modifier".equals(action)) {
            modifierRendezvous(req, resp);
            return;
        }

        logger.info("Ajout d'un rendez-vous.");

        Rendezvous r = new Rendezvous();
        r.setPatientId(Integer.parseInt(req.getParameter("patientId")));
        r.setMedecinId(Integer.parseInt(req.getParameter("medecinId")));
        r.setDateRendezVous(req.getParameter("dateRendezVous"));
        r.setMotif(req.getParameter("motif"));
        r.setStatut("PLANIFIE");

        dao.ajouter(r);
        RmiNotificationService.notifyClients(
                "Nouveau rendez-vous cree pour le patient ID=" + r.getPatientId()
                        + " avec le medecin ID=" + r.getMedecinId()
                        + " le " + r.getDateRendezVous());
        resp.sendRedirect("rendezvous");
    }

    private void modifierRendezvous(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {
        int id = Integer.parseInt(req.getParameter("id"));
        Rendezvous r = dao.getById(id);
        if (r != null) {
            r.setDateRendezVous(req.getParameter("dateRendezVous"));
            r.setMotif(req.getParameter("motif"));
            r.setStatut(req.getParameter("statut"));
            dao.modifier(r);
            RmiNotificationService.notifyClients(
                    "Rendez-vous modifie ! ID=" + r.getId()
                            + ", date=" + r.getDateRendezVous()
                            + ", statut=" + r.getStatut());
        }
        resp.sendRedirect("rendezvous");
    }

    private void supprimerRendezvous(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        try {
            int id = Integer.parseInt(req.getParameter("id"));
            dao.supprimer(id);
            RmiNotificationService.notifyClients("Rendez-vous supprime ! ID=" + id);
            resp.sendRedirect("rendezvous");
        } catch (NumberFormatException e) {
            req.setAttribute("error", "Identifiant rendez-vous invalide.");
            afficherListe(req, resp);
        } catch (BusinessException e) {
            req.setAttribute("error", e.getMessage());
            afficherListe(req, resp);
        }
    }

    private void afficherListe(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        logger.info("Chargement de la liste des rendez-vous");
        req.setAttribute("liste", dao.liste());
        req.setAttribute("patients", patientDAO.liste());
        req.setAttribute("medecins", medecinDAO.liste());
        req.getRequestDispatcher("/WEB-INF/rendezvous.jsp").forward(req, resp);
    }
}
