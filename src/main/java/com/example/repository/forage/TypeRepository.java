package com.example.repository.forage;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.entity.forage.Type;

public interface TypeRepository extends JpaRepository<Type, Integer> {
}
