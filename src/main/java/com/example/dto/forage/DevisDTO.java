package com.example.dto.forage;

import java.time.LocalDate;
import java.util.Date;

public class DevisDTO {
    private int id;
    private String clientNom;
    private String districtNom;
    private LocalDate date;
    private double status;

    public DevisDTO() {
    }

    public DevisDTO(int id, String clientNom, String districtNom, LocalDate date, double status) {
        this.id = id;
        this.clientNom = clientNom;
        this.districtNom = districtNom;
        this.date = date;
        this.status = status;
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
    
    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public double getStatus() {
        return status;
    }

    public void setStatus(double status) {
        this.status = status;
    }

}