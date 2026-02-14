package com.example.service;

import com.example.entity.Carburant;
import com.example.repository.CarburantRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CarburantService {

    @Autowired
    private CarburantRepository carburantRepository;

    public List<Carburant> findAll() {
        return carburantRepository.findAll();
    }
    
    public Carburant findById(int id) {
        return carburantRepository.findById(id).orElse(null);
    }
}