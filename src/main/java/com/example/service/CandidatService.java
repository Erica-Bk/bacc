package com.example.service;

import com.example.entity.Candidat;
import com.example.repository.CandidatRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CandidatService {

    @Autowired
    private CandidatRepository candidatRepository;

    public List<Candidat> findAll() {
        return candidatRepository.findAll();
    }
    
    public Candidat findById(int id) {
        return candidatRepository.findById(id).orElse(null);
    }
}