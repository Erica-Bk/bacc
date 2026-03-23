package com.example.service.forage;

import com.example.entity.forage.StatusDemande;
import com.example.repository.forage.StatusDemandeRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StatusDemandeService {

    @Autowired
    private StatusDemandeRepository statusDemandeRepository;

    public List<StatusDemande> findAll() {
        return statusDemandeRepository.findAll();
    }
    
    public StatusDemande findById(int id) {
        return statusDemandeRepository.findById(id).orElse(null);
    }
}