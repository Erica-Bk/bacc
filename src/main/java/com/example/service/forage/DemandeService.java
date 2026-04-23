package com.example.service.forage;

import com.example.entity.forage.Client;
import com.example.entity.forage.Demande;
import com.example.repository.forage.DemandeRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DemandeService {

    @Autowired
    private DemandeRepository demandeRepository;

    public List<Demande> findAll() {
        return demandeRepository.findAll();
    }

    public List<Demande> findByClient(Client client) {
        return demandeRepository.findByClient(client);
    }
    
    public Demande findById(int id) {
        return demandeRepository.findById(id).orElse(null);
    }

    public Demande save(Demande demande) {
        return demandeRepository.save(demande);
    }

    public void deleteById(int id) {
        demandeRepository.deleteById(id);
    }
}