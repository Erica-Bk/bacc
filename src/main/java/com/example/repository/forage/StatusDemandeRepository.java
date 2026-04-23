package com.example.repository.forage;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.entity.forage.Demande;
import com.example.entity.forage.Status;
import com.example.entity.forage.StatusDemande;


public interface StatusDemandeRepository extends JpaRepository<StatusDemande, Integer> {

    List<StatusDemande> findByDemande(Demande demande);

    List<StatusDemande> findByStatus(Status status);
    
    Optional<StatusDemande> findTopByDemandeOrderByDateDesc(Demande demande);
    
    Optional<StatusDemande> findTopByDemandeOrderByIdDesc(Demande demande);
    
}