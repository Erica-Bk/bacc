package com.example.service.forage;

import com.example.entity.forage.Demande;
import com.example.entity.forage.Status;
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
    
    public List<StatusDemande> findByStatus(Status status) {
        List<StatusDemande> statusDemande = statusDemandeRepository.findByStatus(status);
        return statusDemande;
    }
    
    public StatusDemande save(StatusDemande statusDemande) {
        return statusDemandeRepository.save(statusDemande);
    }
    
    public StatusDemande update(StatusDemande statusDemande) {
        return statusDemandeRepository.save(statusDemande);
    }
    
    public List<StatusDemande> findAllByDemande(Demande demande) {
        List<StatusDemande> statuses = statusDemandeRepository.findByDemande(demande);
        return statuses;
    }

    public StatusDemande findByDemande(Demande demande) {
        List<StatusDemande> statuses = statusDemandeRepository.findByDemande(demande);
        
        if (statuses.isEmpty()) {
            return null;
        }
        
        // Return the most recent status based on date
        return statuses.stream()
            .max((s1, s2) -> s1.getDate().compareTo(s2.getDate()))
            .orElse(null);
    }
    
    // Alternative: Use the more efficient repository method (if you have the correct column name)
    public StatusDemande findLatestByDemande(Demande demande) {
        //return statusDemandeRepository.findTopByDemandeOrderByDateDesc(demande).orElse(null);
        return statusDemandeRepository.findTopByDemandeOrderByIdDesc(demande).orElse(null);
    }
    
    public void deleteById(int id) {
        statusDemandeRepository.deleteById(id);
    }
}