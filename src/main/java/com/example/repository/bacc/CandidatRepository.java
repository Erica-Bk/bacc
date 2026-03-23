package com.example.repository.bacc;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.entity.bacc.Candidat;

public interface CandidatRepository extends JpaRepository<Candidat, Integer> {
}
