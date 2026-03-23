package com.example.dto.bacc;

public class NoteDTO {
    private String candidatNom;
    private String matiereNom;
    private double valeur;

    public NoteDTO() {
    }

    public NoteDTO(String candidatNom, String matiereNom, double valeur) {
        this.candidatNom = candidatNom;
        this.matiereNom = matiereNom;
        this.valeur = valeur;
    }

    // Getters and setters
    public String getCandidatNom() {
        return candidatNom;
    }

    public void setCandidatNom(String candidatNom) {
        this.candidatNom = candidatNom;
    }

    public String getMatiereNom() {
        return matiereNom;
    }

    public void setMatiereNom(String matiereNom) {
        this.matiereNom = matiereNom;
    }

    public double getValeur() {
        return valeur;
    }

    public void setValeur(double valeur) {
        this.valeur = valeur;
    }
}