package com.example.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.entity.Operateur;

public interface OperateurRepository extends JpaRepository<Operateur, Integer> {
    //Operateur findByNomIgnoreCase(String nom);
}
