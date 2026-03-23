package com.example.service.bacc;

import com.example.entity.bacc.Matiere;
import com.example.repository.bacc.MatiereRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MatiereService {

    @Autowired
    private MatiereRepository matiereRepository;

    public List<Matiere> findAll() {
        return matiereRepository.findAll();
    }
    
    public Matiere findById(int id) {
        return matiereRepository.findById(id).orElse(null);
    }
}