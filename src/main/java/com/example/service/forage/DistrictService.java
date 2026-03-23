package com.example.service.forage;

import com.example.entity.forage.District;
import com.example.repository.forage.DistrictRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DistrictService {

    @Autowired
    private DistrictRepository districtRepository;

    public List<District> findAll() {
        return districtRepository.findAll();
    }
    
    public District findById(int id) {
        return districtRepository.findById(id).orElse(null);
    }
}