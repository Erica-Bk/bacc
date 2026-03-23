package com.example.repository.forage;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.entity.forage.Client;

public interface ClientRepository extends JpaRepository<Client, Integer> {
}
