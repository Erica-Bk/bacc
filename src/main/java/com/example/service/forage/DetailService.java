package com.example.service.forage;

import com.example.entity.forage.Demande;
import com.example.entity.forage.Detail;
import com.example.entity.forage.Devis;
import com.example.entity.forage.Status;
import com.example.entity.forage.StatusDemande;
import com.example.repository.forage.DetailRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DetailService {

    @Autowired
    private DetailRepository detailRepository;

    public List<Detail> findAll() {
        return detailRepository.findAll();
    }
    
    public Detail findById(int id) {
        return detailRepository.findById(id).orElse(null);
    }

    public Detail save(Detail detail) {
        return detailRepository.save(detail);
    }

    public List<Detail> findByDevis(Devis devis) {
        return detailRepository.findByDevis(devis);
    }

    public void deleteById(int id) {
        detailRepository.deleteById(id);
    }

    public double getChiffreDAffaireProfessionel(DevisService devisService, Demande demande) {
        double chiffre = 0;
        List<Devis> demandeDevis = devisService.findDemandeDevis(demande);
    
        for(int i = 0; i < demandeDevis.size(); i++){
            List<Detail> details = detailRepository.findByDevis(demandeDevis.get(i));
            for(int j = 0; j < details.size(); j++){ 
                chiffre += details.get(j).getMontant();
            }
        }
    
        return chiffre;
    }
    
}