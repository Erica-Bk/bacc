package com.example.repository.forage;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.entity.forage.Status;

public interface StatusRepository extends JpaRepository<Status, Integer> {
}
