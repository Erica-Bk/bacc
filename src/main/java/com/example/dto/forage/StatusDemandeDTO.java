package com.example.dto.forage;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class StatusDemandeDTO {
    private int id;
    private LocalDateTime dateStatus;
    private String observation;
    private String statusNom;
    private int demandeId;
    private LocalDate dateDemande;
    private String clientNom;
    private String clientContact;
    private String districtNom;
    
    // Default constructor
    public StatusDemandeDTO() {
    }
    
    // Parameterized constructor
    public StatusDemandeDTO(int id, LocalDateTime dateStatus, String observation, 
                           String statusNom, int demandeId, LocalDate dateDemande, 
                           String clientNom, String clientContact, String districtNom) {
        this.id = id;
        this.dateStatus = dateStatus;
        this.observation = observation;
        this.statusNom = statusNom;
        this.demandeId = demandeId;
        this.dateDemande = dateDemande;
        this.clientNom = clientNom;
        this.clientContact = clientContact;
        this.districtNom = districtNom;
    }
    
    // Getters and Setters
    public int getId() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }
    
    public LocalDateTime getDateStatus() {
        return dateStatus;
    }
    
    public void setDateStatus(LocalDateTime dateStatus) {
        this.dateStatus = dateStatus;
    }
    
    public String getObservation() {
        return observation;
    }
    
    public void setObservation(String observation) {
        this.observation = observation;
    }
    
    public String getStatusNom() {
        return statusNom;
    }
    
    public void setStatusNom(String statusNom) {
        this.statusNom = statusNom;
    }
    
    public int getDemandeId() {
        return demandeId;
    }
    
    public void setDemandeId(int demandeId) {
        this.demandeId = demandeId;
    }
    
    public LocalDate getDateDemande() {
        return dateDemande;
    }
    
    public void setDateDemande(LocalDate dateDemande) {
        this.dateDemande = dateDemande;
    }
    
    public String getClientNom() {
        return clientNom;
    }
    
    public void setClientNom(String clientNom) {
        this.clientNom = clientNom;
    }
    
    public String getClientContact() {
        return clientContact;
    }
    
    public void setClientContact(String clientContact) {
        this.clientContact = clientContact;
    }
    
    public String getDistrictNom() {
        return districtNom;
    }
    
    public void setDistrictNom(String districtNom) {
        this.districtNom = districtNom;
    }
    
    // Optional: toString method for debugging
    @Override
    public String toString() {
        return "StatusDemandeDTO{" +
                "id=" + id +
                ", dateStatus=" + dateStatus +
                ", observation='" + observation + '\'' +
                ", statusNom='" + statusNom + '\'' +
                ", demandeId=" + demandeId +
                ", dateDemande=" + dateDemande +
                ", clientNom='" + clientNom + '\'' +
                ", clientContact='" + clientContact + '\'' +
                ", districtNom='" + districtNom + '\'' +
                '}';
    }
}