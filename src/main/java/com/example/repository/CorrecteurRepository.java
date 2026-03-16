package com.example.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.entity.Correcteur;

public interface CorrecteurRepository extends JpaRepository<Correcteur, Integer> {
}
