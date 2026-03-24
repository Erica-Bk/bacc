package com.example.repository.forage;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.entity.forage.Demande;
import com.example.entity.forage.StatusDemande;

public interface StatusDemandeRepository extends JpaRepository<StatusDemande, Integer> {

    // Change from Optional to List to handle multiple statuses
    List<StatusDemande> findByDemande(Demande demande);
    
    // Fixed method name - remove the incorrect 'Status' part
    // The correct property path is 'date' not 'dateStatus'
    Optional<StatusDemande> findTopByDemandeOrderByDateDesc(Demande demande);
    
    // Alternative: If you need to order by date_status column
    // Optional<StatusDemande> findTopByDemandeOrderByDateStatusDesc(Demande demande);
}