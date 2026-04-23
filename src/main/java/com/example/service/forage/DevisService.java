package com.example.service.forage;

import com.example.entity.forage.Demande;
import com.example.entity.forage.Detail;
import com.example.entity.forage.Devis;
import com.example.repository.forage.DevisRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DevisService {

    @Autowired
    private DevisRepository devisRepository;

    public List<Devis> findAll() {
        return devisRepository.findAll();
    }
    
    public Devis findById(int id) {
        return devisRepository.findById(id).orElse(null);
    }
    
    public Devis findByDemandeId(int idDemande) {
        return devisRepository.findByDemandeId(idDemande);
    }

    public Devis save(Devis devis) {
        return devisRepository.save(devis);
    }

    public void deleteById(int id) {
        devisRepository.deleteById(id);
    }
    
    public List<Devis> findDemandeDevis(Demande demande) {
        return devisRepository.findByDemande(demande);
    }
}