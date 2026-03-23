package com.example.repository.forage;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.entity.forage.Detail;

public interface DetailRepository extends JpaRepository<Detail, Integer> {
}
