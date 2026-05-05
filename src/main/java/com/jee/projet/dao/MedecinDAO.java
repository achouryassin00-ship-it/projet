package com.jee.projet.dao;

import com.jee.projet.exception.BusinessException;
import com.jee.projet.model.Medecin;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

public class MedecinDAO {
    private static final Logger logger = Logger.getLogger(MedecinDAO.class.getName());

    public void ajouter(Medecin m) {
        try (Connection conn = DBConnection.getConnection()) {
            if (conn == null) {
                logger.severe("Connexion BD indisponible.");
                return;
            }

            String sql = "INSERT INTO medecin(nom,prenom,specialite,email) VALUES(?,?,?,?)";
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, m.getNom());
                ps.setString(2, m.getPrenom());
                ps.setString(3, m.getSpecialite());
                ps.setString(4, m.getEmail());
                int result = ps.executeUpdate();
                logger.info("Medecin ajoute: " + result + " ligne(s)");
            }
        } catch (SQLException e) {
            logger.severe("Erreur lors de l'ajout du medecin: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public List<Medecin> liste() {
        List<Medecin> list = new ArrayList<>();

        try (Connection conn = DBConnection.getConnection()) {
            if (conn == null) {
                logger.severe("Connexion BD indisponible.");
                return list;
            }

            String sql = "SELECT * FROM medecin";
            try (PreparedStatement ps = conn.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    Medecin m = new Medecin();
                    m.setId(rs.getInt("id"));
                    m.setNom(rs.getString("nom"));
                    m.setPrenom(rs.getString("prenom"));
                    m.setSpecialite(rs.getString("specialite"));
                    m.setEmail(rs.getString("email"));
                    list.add(m);
                }
            }

            logger.info(list.size() + " medecin(s) recuperes");
        } catch (SQLException e) {
            logger.severe("Erreur lors de la recuperation des medecins: " + e.getMessage());
            e.printStackTrace();
        }

        return list;
    }

    public Medecin getById(int id) {
        try (Connection conn = DBConnection.getConnection()) {
            if (conn == null) {
                return null;
            }

            String sql = "SELECT * FROM medecin WHERE id = ?";
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, id);

                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        Medecin m = new Medecin();
                        m.setId(rs.getInt("id"));
                        m.setNom(rs.getString("nom"));
                        m.setPrenom(rs.getString("prenom"));
                        m.setSpecialite(rs.getString("specialite"));
                        m.setEmail(rs.getString("email"));
                        return m;
                    }
                }
            }
        } catch (SQLException e) {
            logger.severe("Erreur lors de la lecture du medecin: " + e.getMessage());
            e.printStackTrace();
        }

        return null;
    }

    public void supprimer(int id) throws BusinessException {
        try (Connection conn = DBConnection.getConnection()) {
            if (conn == null) {
                throw new BusinessException("Connexion a la base de donnees impossible.");
            }

            try (PreparedStatement deleteRendezvous = conn.prepareStatement(
                    "DELETE FROM rendezvous WHERE medecinId=?")) {
                deleteRendezvous.setInt(1, id);
                deleteRendezvous.executeUpdate();
            }

            String sql = "DELETE FROM medecin WHERE id = ?";
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, id);
                int rows = ps.executeUpdate();
                if (rows == 0) {
                    throw new BusinessException("Medecin introuvable ou deja supprime.");
                }
            }

            logger.info("Medecin supprime avec succes");
        } catch (BusinessException e) {
            throw e;
        } catch (SQLException e) {
            logger.severe("Erreur suppression medecin: " + e.getMessage());
            throw new BusinessException("Suppression du medecin impossible.");
        }
    }
}
