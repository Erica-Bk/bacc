package com.example.repository.forage;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.entity.forage.Demande;

public interface DemandeRepository extends JpaRepository<Demande, Integer> {
}
