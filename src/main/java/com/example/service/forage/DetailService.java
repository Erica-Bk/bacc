package com.example.service.forage;

import com.example.entity.forage.Detail;
import com.example.repository.forage.DetailRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DetailService {

    @Autowired
    private DetailRepository detailRepository;

    public List<Detail> findAll() {
        return detailRepository.findAll();
    }
    
    public Detail findById(int id) {
        return detailRepository.findById(id).orElse(null);
    }
}