package com.example.dto.forage;

import java.util.Date;

public class ServiceDTO {
    private String clientNom;
    private String districtNom;
    private String typeNom;
    private double montant;
    private Date date;
    private String status;

    public ServiceDTO() {
    }

    public ServiceDTO(String clientNom, String districtNom,  String typeNom, double montant, Date date, String status) {
        this.clientNom = clientNom;
        this.districtNom = districtNom;
        this.typeNom = typeNom;
        this.montant = montant;
        this.date = date;
        this.status = status;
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

    public String getTypeNom() {
        return typeNom;
    }

    public void setTypeNom(String typeNom) {
        this.typeNom = typeNom;
    }

    public double getMontant() {
        return montant;
    }

    public void setMontant(double montant) {
        this.montant = montant;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

}