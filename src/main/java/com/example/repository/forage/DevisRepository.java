package com.example.repository.forage;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.entity.forage.Devis;

public interface DevisRepository extends JpaRepository<Devis, Integer> {
    Devis findByDemandeId(int demandeId);
}

