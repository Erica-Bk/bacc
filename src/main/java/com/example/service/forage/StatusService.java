package com.example.service.forage;

import com.example.entity.forage.Status;
import com.example.repository.forage.StatusRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StatusService {

    @Autowired
    private StatusRepository statusRepository;

    public List<Status> findAll() {
        return statusRepository.findAll();
    }
    
    public Status findById(int id) {
        return statusRepository.findById(id).orElse(null);
    }
}