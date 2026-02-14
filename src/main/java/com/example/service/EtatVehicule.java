package com.example.service;

import com.example.entity.Vehicule;

import java.time.LocalDateTime;

public class EtatVehicule {

    private Vehicule vehicule;
    private LocalDateTime dispoTnr;

    public EtatVehicule(Vehicule vehicule, LocalDateTime dispoTnr) {
        this.vehicule = vehicule;
        this.dispoTnr = dispoTnr;
    }

    public Vehicule getVehicule() {
        return vehicule;
    }

    public LocalDateTime getDispoTnr() {
        return dispoTnr;
    }

    public void setDispoTnr(LocalDateTime dispoTnr) {
        this.dispoTnr = dispoTnr;
    }
}
