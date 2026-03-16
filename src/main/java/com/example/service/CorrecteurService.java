package com.example.service;

import com.example.entity.Correcteur;
import com.example.repository.CorrecteurRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CorrecteurService {

    @Autowired
    private CorrecteurRepository correcteurRepository;

    public List<Correcteur> findAll() {
        return correcteurRepository.findAll();
    }
    
    public Correcteur findById(int id) {
        return correcteurRepository.findById(id).orElse(null);
    }
}