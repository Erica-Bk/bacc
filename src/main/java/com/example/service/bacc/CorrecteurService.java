package com.example.service.bacc;

import com.example.entity.bacc.Correcteur;
import com.example.repository.bacc.CorrecteurRepository;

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