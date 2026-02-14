package com.example.dto;

import java.time.LocalDate;
import java.util.List;

public class OptimisationDTO {
    private LocalDate date;
    private int tempsAttente;
    private List<GroupeDTO> groupes;
    private List<TrajetDTO> trajets;

    private double vitesseMoyenne;

    public OptimisationDTO(LocalDate date, int tempsAttente, double vitesseMoyenne,
            List<GroupeDTO> groupes, List<TrajetDTO> trajets) {
        this.date = date;
        this.tempsAttente = tempsAttente;
        this.vitesseMoyenne = vitesseMoyenne;
        this.groupes = groupes;
        this.trajets = trajets;
    }

    public double getVitesseMoyenne() {
        return vitesseMoyenne;
    }

    public LocalDate getDate() {
        return date;
    }

    public int getTempsAttente() {
        return tempsAttente;
    }

    public List<GroupeDTO> getGroupes() {
        return groupes;
    }

    public List<TrajetDTO> getTrajets() {
        return trajets;
    }
}
