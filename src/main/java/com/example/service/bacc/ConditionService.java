package com.example.service.bacc;

import com.example.entity.bacc.Condition;
import com.example.repository.bacc.ConditionRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ConditionService {

    @Autowired
    private ConditionRepository conditionRepository;

    public List<Condition> findAll() {
        return conditionRepository.findAll();
    }
    
    public Condition findById(int id) {
        return conditionRepository.findById(id).orElse(null);
    }
}