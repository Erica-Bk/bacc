package com.example.dto.bacc;

import java.time.LocalDateTime;
import java.util.List;

public class GroupeDTO {
    private LocalDateTime debut;
    private LocalDateTime fin;
    private List<ReservationDTO> reservations;

    public GroupeDTO(LocalDateTime debut, LocalDateTime fin, List<ReservationDTO> reservations) {
        this.debut = debut;
        this.fin = fin;
        this.reservations = reservations;
    }

    public LocalDateTime getDebut() { return debut; }
    public LocalDateTime getFin() { return fin; }
    public List<ReservationDTO> getReservations() { return reservations; }
}
