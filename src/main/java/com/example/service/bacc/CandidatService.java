package com.example.service.bacc;

import com.example.entity.bacc.Candidat;
import com.example.repository.bacc.CandidatRepository;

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