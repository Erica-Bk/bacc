package com.example.repository.forage;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.entity.forage.Detail;
import com.example.entity.forage.Devis;

public interface DetailRepository extends JpaRepository<Detail, Integer> {
    List<Detail> findByDevis(Devis devis);
}
