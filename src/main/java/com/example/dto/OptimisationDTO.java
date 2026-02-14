package com.example.dto;

import java.time.LocalDate;
import java.util.List;

public class OptimisationDTO {
    private LocalDate date;
    private int tempsAttente;
    private List<GroupeDTO> groupes;

    public OptimisationDTO(LocalDate date, int tempsAttente, List<GroupeDTO> groupes) {
        this.date = date;
        this.tempsAttente = tempsAttente;
        this.groupes = groupes;
    }

    public LocalDate getDate() { return date; }
    public int getTempsAttente() { return tempsAttente; }
    public List<GroupeDTO> getGroupes() { return groupes; }
}
