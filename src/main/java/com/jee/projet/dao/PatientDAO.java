package com.jee.projet.dao;

import com.jee.projet.exception.BusinessException;
import com.jee.projet.model.Patient;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLIntegrityConstraintViolationException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class PatientDAO {

    public boolean emailExiste(String email) {
        String normalizedEmail = email == null ? "" : email.trim().toLowerCase(Locale.ROOT);

        try (Connection conn = DBConnection.getConnection()) {
            if (conn == null) {
                return false;
            }

            String sql = "SELECT COUNT(*) FROM patient WHERE LOWER(email)=?";
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, normalizedEmail);

                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        return rs.getInt(1) > 0;
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    public void ajouter(Patient p) throws BusinessException {
        String email = p.getEmail() == null ? "" : p.getEmail().trim();
        p.setEmail(email);

        if (emailExiste(email)) {
            throw new BusinessException("Cet email existe deja.");
        }

        try (Connection conn = DBConnection.getConnection()) {
            if (conn == null) {
                throw new BusinessException("Connexion a la base de donnees impossible.");
            }

            String sql = "INSERT INTO patient(nom,prenom,email,telephone,dateNaissance) VALUES(?,?,?,?,?)";
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, p.getNom());
                ps.setString(2, p.getPrenom());
                ps.setString(3, p.getEmail());
                ps.setString(4, p.getTelephone());
                ps.setString(5, p.getDateNaissance());
                ps.executeUpdate();
            }
        } catch (SQLIntegrityConstraintViolationException e) {
            throw new BusinessException("Cet email est deja utilise.");
        } catch (SQLException e) {
            throw new BusinessException("Erreur base de donnees.");
        }
    }

    public List<Patient> liste() {
        List<Patient> list = new ArrayList<>();

        try (Connection conn = DBConnection.getConnection()) {
            if (conn == null) {
                return list;
            }

            String sql = "SELECT * FROM patient";
            try (PreparedStatement ps = conn.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    Patient p = new Patient();
                    p.setId(rs.getInt("id"));
                    p.setNom(rs.getString("nom"));
                    p.setPrenom(rs.getString("prenom"));
                    p.setEmail(rs.getString("email"));
                    p.setTelephone(rs.getString("telephone"));
                    p.setDateNaissance(rs.getString("dateNaissance"));
                    list.add(p);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    public void supprimer(int id) throws BusinessException {
        try (Connection conn = DBConnection.getConnection()) {
            if (conn == null) {
                throw new BusinessException("Connexion a la base de donnees impossible.");
            }

            try (PreparedStatement deleteRendezvous = conn.prepareStatement(
                    "DELETE FROM rendezvous WHERE patientId=?")) {
                deleteRendezvous.setInt(1, id);
                deleteRendezvous.executeUpdate();
            }

            String sql = "DELETE FROM patient WHERE id=?";
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, id);
                int rows = ps.executeUpdate();
                if (rows == 0) {
                    throw new BusinessException("Patient introuvable ou deja supprime.");
                }
            }
        } catch (BusinessException e) {
            throw e;
        } catch (SQLException e) {
            throw new BusinessException("Suppression du patient impossible.");
        }
    }
}
