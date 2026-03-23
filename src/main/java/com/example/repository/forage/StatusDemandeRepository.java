package com.example.repository.forage;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.entity.forage.StatusDemande;

public interface StatusDemandeRepository extends JpaRepository<StatusDemande, Integer> {
}
