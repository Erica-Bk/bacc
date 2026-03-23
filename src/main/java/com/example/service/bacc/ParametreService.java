package com.example.service.bacc;

import com.example.entity.bacc.Parametre;
import com.example.repository.bacc.ParametreRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ParametreService {

    @Autowired
    private ParametreRepository parametreRepository;

    public List<Parametre> findAll() {
        return parametreRepository.findAll();
    }
    
    public Parametre findById(int id) {
        return parametreRepository.findById(id).orElse(null);
    }
}