package com.example.dto.forage;

import java.time.LocalDateTime;

public class DemandeDTO {
    private int id;
    private String clientNom;
    private String districtNom;
    private LocalDateTime date;
    private String status;
    private String observation;

    public DemandeDTO() {
    }

    public DemandeDTO(int id, String clientNom, String districtNom, LocalDateTime date, String status, String observation) {
        this.id = id;
        this.clientNom = clientNom;
        this.districtNom = districtNom;
        this.date = date;
        this.status = status;
        this.observation = observation;
    }


    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getClientNom() {
        return clientNom;
    }

    public void setClientNom(String clientNom) {
        this.clientNom = clientNom;
    }

    public String getDistrictNom() {
        return districtNom;
    }

    public void setDistrictNom(String districtNom) {
        this.districtNom = districtNom;
    }
    
    public LocalDateTime getDate() {
        return date;
    }

    public void setDate(LocalDateTime date) {
        this.date = date;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getObservation() {
        return observation;
    }

    public void setObservation(String observation) {
        this.observation = observation;
    }

}