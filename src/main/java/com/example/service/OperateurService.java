package com.example.service;

import com.example.entity.Operateur;
import com.example.repository.OperateurRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OperateurService {

    @Autowired
    private OperateurRepository operateurRepository;

    public List<Operateur> findAll() {
        return operateurRepository.findAll();
    }
    
    public Operateur findById(int id) {
        return operateurRepository.findById(id).orElse(null);
    }
}