package com.example.repository.forage;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.entity.forage.Client;
import com.example.entity.forage.Demande;

public interface DemandeRepository extends JpaRepository<Demande, Integer> {
    List<Demande> findByClient(Client client);
}
