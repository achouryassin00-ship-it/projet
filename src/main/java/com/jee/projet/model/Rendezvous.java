package com.jee.projet.model;

public class Rendezvous {
    private int id;
    private int patientId;
    private int medecinId;
    private String dateRendezVous;
    private String motif;
    private String statut;
    
    // Pour l'affichage (noms)
    private String patientNom;
    private String medecinNom;

    public Rendezvous() {}

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getPatientId() { return patientId; }
    public void setPatientId(int patientId) { this.patientId = patientId; }

    public int getMedecinId() { return medecinId; }
    public void setMedecinId(int medecinId) { this.medecinId = medecinId; }

    public String getDateRendezVous() { return dateRendezVous; }
    public void setDateRendezVous(String dateRendezVous) { this.dateRendezVous = dateRendezVous; }

    public String getMotif() { return motif; }
    public void setMotif(String motif) { this.motif = motif; }

    public String getStatut() { return statut; }
    public void setStatut(String statut) { this.statut = statut; }

    public String getPatientNom() { return patientNom; }
    public void setPatientNom(String patientNom) { this.patientNom = patientNom; }

    public String getMedecinNom() { return medecinNom; }
    public void setMedecinNom(String medecinNom) { this.medecinNom = medecinNom; }
}

