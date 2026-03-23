package com.example.service.forage;

import com.example.entity.forage.Type;
import com.example.repository.forage.TypeRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TypeService {

    @Autowired
    private TypeRepository typeRepository;

    public List<Type> findAll() {
        return typeRepository.findAll();
    }
    
    public Type findById(int id) {
        return typeRepository.findById(id).orElse(null);
    }
}