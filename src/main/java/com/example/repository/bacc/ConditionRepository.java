package com.example.repository.bacc;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.entity.bacc.Condition;

public interface ConditionRepository extends JpaRepository<Condition, Integer> {
}
