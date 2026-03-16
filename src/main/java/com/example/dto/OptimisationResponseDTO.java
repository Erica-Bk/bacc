package com.example.dto;

import java.time.LocalDate;

public class OptimisationResponseDTO {

    private LocalDate date;

    public OptimisationResponseDTO(LocalDate date) {
        this.date = date;
    }

    public LocalDate getDate() {
        return date;
    }
}
