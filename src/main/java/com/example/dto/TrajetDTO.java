package com.example.dto;

import java.time.LocalDateTime;
import java.util.List;

public class TrajetDTO {
    private String vehicule;
    private String carburant;
    private LocalDateTime heureDepart;
    private LocalDateTime heureRetourTnr;
    private int dureeMinutes;

    private List<ReservationDTO> depots;

    public TrajetDTO(String vehicule, String carburant,
                     LocalDateTime heureDepart, LocalDateTime heureRetourTnr,
                     int dureeMinutes, List<ReservationDTO> depots) {
        this.vehicule = vehicule;
        this.carburant = carburant;
        this.heureDepart = heureDepart;
        this.heureRetourTnr = heureRetourTnr;
        this.dureeMinutes = dureeMinutes;
        this.depots = depots;
    }

    public String getVehicule() { return vehicule; }
    public String getCarburant() { return carburant; }
    public LocalDateTime getHeureDepart() { return heureDepart; }
    public LocalDateTime getHeureRetourTnr() { return heureRetourTnr; }
    public int getDureeMinutes() { return dureeMinutes; }
    public List<ReservationDTO> getDepots() { return depots; }
}
