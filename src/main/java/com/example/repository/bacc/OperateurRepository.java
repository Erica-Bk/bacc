package com.example.repository.bacc;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.entity.bacc.Operateur;

public interface OperateurRepository extends JpaRepository<Operateur, Integer> {
    //Operateur findByNomIgnoreCase(String nom);
}
