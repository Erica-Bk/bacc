package com.example.controller;

import com.example.dto.OptimisationResponseDTO;
import com.example.service.OptimisationService;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@RestController
@RequestMapping("/api")
public class OptimisationController {

    private final OptimisationService optimisationService;

    public OptimisationController(OptimisationService optimisationService) {
        this.optimisationService = optimisationService;
    }

    @GetMapping("/optimisation")
    public OptimisationResponseDTO optimiser(@RequestParam("date") LocalDate date) {
        return optimisationService.optimiser(date);
    }
}
