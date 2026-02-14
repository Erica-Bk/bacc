package com.example.service;

import com.example.dto.OptimisationResponseDTO;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class OptimisationService {

    public OptimisationResponseDTO optimiser(LocalDate date) {
        return new OptimisationResponseDTO(date);
    }
}
