package com.example.dto.bacc;

import java.time.LocalDateTime;

public class ReservationDTO {
    private int id;
    private String nom;
    private String prenom;
    private int nbrPersonnes;
    private LocalDateTime dateHeureArrivee;
    private String hotel;

    public ReservationDTO(int id, String nom, String prenom, int nbrPersonnes,
                          LocalDateTime dateHeureArrivee, String hotel) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.nbrPersonnes = nbrPersonnes;
        this.dateHeureArrivee = dateHeureArrivee;
        this.hotel = hotel;
    }

    public int getId() { return id; }
    public String getNom() { return nom; }
    public String getPrenom() { return prenom; }
    public int getNbrPersonnes() { return nbrPersonnes; }
    public LocalDateTime getDateHeureArrivee() { return dateHeureArrivee; }
    public String getHotel() { return hotel; }
}
