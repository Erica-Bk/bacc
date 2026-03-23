package com.example.dto.bacc;

import java.time.LocalDate;
import java.util.List;

public class OptimisationDTO {
    private LocalDate date;
    private int tempsAttente;
    private List<GroupeDTO> groupes;
    private List<TrajetDTO> trajets;
    private List<ReservationDTO> reservationsNonAssignees;
    private double vitesseMoyenne;

    public OptimisationDTO(LocalDate date, int tempsAttente, double vitesseMoyenne,
            List<GroupeDTO> groupes, List<TrajetDTO> trajets) {
        this.date = date;
        this.tempsAttente = tempsAttente;
        this.vitesseMoyenne = vitesseMoyenne;
        this.groupes = groupes;
        this.trajets = trajets;
        this.reservationsNonAssignees = List.of();
    }

    public OptimisationDTO(LocalDate date, int tempsAttente, double vitesseMoyenne,
            List<GroupeDTO> groupes, List<TrajetDTO> trajets, List<ReservationDTO> reservationsNonAssignees) {
        this.date = date;
        this.tempsAttente = tempsAttente;
        this.vitesseMoyenne = vitesseMoyenne;
        this.groupes = groupes;
        this.trajets = trajets;
        this.reservationsNonAssignees = reservationsNonAssignees;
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

    public List<ReservationDTO> getReservationsNonAssignees() {
        return reservationsNonAssignees;
    }

    public void setReservationsNonAssignees(List<ReservationDTO> reservationsNonAssignees) {
        this.reservationsNonAssignees = reservationsNonAssignees;
    }
}