package com.example.repository.forage;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.entity.forage.District;

public interface DistrictRepository extends JpaRepository<District, Integer> {
}
