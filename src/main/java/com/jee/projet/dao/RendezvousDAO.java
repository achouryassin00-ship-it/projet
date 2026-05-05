package com.jee.projet.dao;

import com.jee.projet.exception.BusinessException;
import com.jee.projet.model.Rendezvous;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

public class RendezvousDAO {
    private static final Logger logger = Logger.getLogger(RendezvousDAO.class.getName());

    public void ajouter(Rendezvous r) {
        try (Connection conn = DBConnection.getConnection()) {
            if (conn == null) {
                logger.severe("Connexion BD indisponible.");
                return;
            }

            String sql = "INSERT INTO rendezvous(patientId,medecinId,dateRendezVous,motif,statut) VALUES(?,?,?,?,?)";
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, r.getPatientId());
                ps.setInt(2, r.getMedecinId());
                ps.setString(3, r.getDateRendezVous());
                ps.setString(4, r.getMotif());
                ps.setString(5, r.getStatut() != null ? r.getStatut() : "PLANIFIE");
                int result = ps.executeUpdate();
                logger.info("Rendez-vous ajoute: " + result + " ligne(s)");
            }
        } catch (SQLException e) {
            logger.severe("Erreur lors de l'ajout du rendez-vous: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public List<Rendezvous> liste() {
        List<Rendezvous> list = new ArrayList<>();

        try (Connection conn = DBConnection.getConnection()) {
            if (conn == null) {
                logger.severe("Connexion BD indisponible.");
                return list;
            }

            String sql = "SELECT r.*, p.nom as patientNom, m.nom as medecinNom FROM rendezvous r "
                    + "LEFT JOIN patient p ON r.patientId = p.id "
                    + "LEFT JOIN medecin m ON r.medecinId = m.id";
            try (PreparedStatement ps = conn.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    Rendezvous r = mapRendezvous(rs);
                    r.setPatientNom(rs.getString("patientNom"));
                    r.setMedecinNom(rs.getString("medecinNom"));
                    list.add(r);
                }
            }

            logger.info(list.size() + " rendez-vous recuperes");
        } catch (SQLException e) {
            logger.severe("Erreur lors de la recuperation des rendez-vous: " + e.getMessage());
            e.printStackTrace();
        }

        return list;
    }

    public Rendezvous getById(int id) {
        try (Connection conn = DBConnection.getConnection()) {
            if (conn == null) {
                return null;
            }

            String sql = "SELECT r.*, p.nom as patientNom, m.nom as medecinNom FROM rendezvous r "
                    + "LEFT JOIN patient p ON r.patientId = p.id "
                    + "LEFT JOIN medecin m ON r.medecinId = m.id WHERE r.id = ?";
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, id);

                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        Rendezvous r = mapRendezvous(rs);
                        r.setPatientNom(rs.getString("patientNom"));
                        r.setMedecinNom(rs.getString("medecinNom"));
                        return r;
                    }
                }
            }
        } catch (SQLException e) {
            logger.severe("Erreur lecture rendez-vous: " + e.getMessage());
            e.printStackTrace();
        }

        return null;
    }

    public void modifier(Rendezvous r) {
        try (Connection conn = DBConnection.getConnection()) {
            if (conn == null) {
                return;
            }

            String sql = "UPDATE rendezvous SET dateRendezVous=?, motif=?, statut=? WHERE id=?";
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, r.getDateRendezVous());
                ps.setString(2, r.getMotif());
                ps.setString(3, r.getStatut());
                ps.setInt(4, r.getId());
                ps.executeUpdate();
            }

            logger.info("Rendez-vous modifie");
        } catch (SQLException e) {
            logger.severe("Erreur modification rendez-vous: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public void supprimer(int id) throws BusinessException {
        try (Connection conn = DBConnection.getConnection()) {
            if (conn == null) {
                throw new BusinessException("Connexion a la base de donnees impossible.");
            }

            String sql = "DELETE FROM rendezvous WHERE id = ?";
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, id);
                int rows = ps.executeUpdate();
                if (rows == 0) {
                    throw new BusinessException("Rendez-vous introuvable ou deja supprime.");
                }
            }

            logger.info("Rendez-vous supprime");
        } catch (BusinessException e) {
            throw e;
        } catch (SQLException e) {
            logger.severe("Erreur suppression rendez-vous: " + e.getMessage());
            throw new BusinessException("Suppression du rendez-vous impossible.");
        }
    }

    public List<Rendezvous> getByPatient(int patientId) {
        return getByForeignKey("patientId", patientId);
    }

    public List<Rendezvous> getByMedecin(int medecinId) {
        return getByForeignKey("medecinId", medecinId);
    }

    private List<Rendezvous> getByForeignKey(String column, int id) {
        List<Rendezvous> list = new ArrayList<>();

        try (Connection conn = DBConnection.getConnection()) {
            if (conn == null) {
                return list;
            }

            String sql = "SELECT r.*, p.nom as patientNom, m.nom as medecinNom FROM rendezvous r "
                    + "LEFT JOIN patient p ON r.patientId = p.id "
                    + "LEFT JOIN medecin m ON r.medecinId = m.id WHERE r." + column + " = ?";
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, id);

                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        Rendezvous r = mapRendezvous(rs);
                        r.setPatientNom(rs.getString("patientNom"));
                        r.setMedecinNom(rs.getString("medecinNom"));
                        list.add(r);
                    }
                }
            }
        } catch (SQLException e) {
            logger.severe("Erreur lecture rendez-vous lies: " + e.getMessage());
            e.printStackTrace();
        }

        return list;
    }

    private Rendezvous mapRendezvous(ResultSet rs) throws SQLException {
        Rendezvous r = new Rendezvous();
        r.setId(rs.getInt("id"));
        r.setPatientId(rs.getInt("patientId"));
        r.setMedecinId(rs.getInt("medecinId"));
        r.setDateRendezVous(rs.getString("dateRendezVous"));
        r.setMotif(rs.getString("motif"));
        r.setStatut(rs.getString("statut"));
        return r;
    }
}
