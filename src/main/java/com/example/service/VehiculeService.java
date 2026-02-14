package com.example.service;

import com.example.entity.Vehicule;
import com.example.repository.VehiculeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VehiculeService {

    @Autowired
    private VehiculeRepository vehiculeRepository;

    public List<Vehicule> findAll() {
        return vehiculeRepository.findAll();
    }

    public Vehicule findById(int id) {
        return vehiculeRepository.findById(id).orElse(null);
    }

    public Vehicule save(Vehicule vehicule) {
        return vehiculeRepository.save(vehicule);
    }

    public void deleteById(int id) {
        vehiculeRepository.deleteById(id);
    }

}