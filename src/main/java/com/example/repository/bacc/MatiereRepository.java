package com.example.repository.bacc;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.entity.bacc.Matiere;

@Repository
public interface MatiereRepository extends JpaRepository<Matiere, Integer> {
}