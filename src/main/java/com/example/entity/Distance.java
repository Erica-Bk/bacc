package com.example.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "distance")
public class Distance {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @ManyToOne
    @JoinColumn(name = "id_hotel1", nullable = false)
    private Hotel hotel1;

    @ManyToOne
    @JoinColumn(name = "id_hotel2", nullable = false)
    private Hotel hotel2;

    @Column(name = "distance_km", nullable = false)
    private double distanceKm;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Hotel getHotel1() {
        return hotel1;
    }

    public void setHotel1(Hotel hotel1) {
        this.hotel1 = hotel1;
    }

    public Hotel getHotel2() {
        return hotel2;
    }

    public void setHotel2(Hotel hotel2) {
        this.hotel2 = hotel2;
    }

    public double getDistanceKm() {
        return distanceKm;
    }

    public void setDistanceKm(double distanceKm) {
        this.distanceKm = distanceKm;
    }
}

