package com.example.service;

import com.example.dto.GroupeDTO;
import com.example.dto.OptimisationDTO;
import com.example.dto.ReservationDTO;
import com.example.entity.Parametre;
import com.example.entity.Reservation;
import com.example.repository.ParametreRepository;
import com.example.repository.ReservationRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class OptimisationService {

    private final ReservationRepository reservationRepository;
    private final ParametreRepository parametreRepository;

    public OptimisationService(ReservationRepository reservationRepository,
                              ParametreRepository parametreRepository) {
        this.reservationRepository = reservationRepository;
        this.parametreRepository = parametreRepository;
    }

    public OptimisationDTO optimiser(LocalDate date) {
        int ta = recupererTempsAttente();
        List<Reservation> reservations = recupererReservationsDuJour(date);
        List<GroupeDTO> groupes = creerGroupes(reservations, ta);
        return new OptimisationDTO(date, ta, groupes);
    }

    private int recupererTempsAttente() {
        Parametre p = parametreRepository.findTopByOrderByIdDesc()
                .orElseThrow(() -> new RuntimeException("Parametre introuvable (table parametre vide)"));
        return p.getTempsAttente();
    }

    private List<Reservation> recupererReservationsDuJour(LocalDate date) {
        LocalDateTime debut = date.atStartOfDay();
        LocalDateTime fin = date.plusDays(1).atStartOfDay().minusNanos(1);
        return reservationRepository.findByDateHeureArriveeBetweenOrderByDateHeureArriveeAsc(debut, fin);
    }

    private List<GroupeDTO> creerGroupes(List<Reservation> reservations, int taMinutes) {
        List<GroupeDTO> groupes = new ArrayList<>();
        boolean[] dejaPris = new boolean[reservations.size()];

        for (int i = 0; i < reservations.size(); i++) {
            if (dejaPris[i]) continue;

            Reservation r0 = reservations.get(i);
            LocalDateTime debut = r0.getDateHeureArrivee();
            LocalDateTime fin = debut.plusMinutes(taMinutes);

            List<ReservationDTO> list = new ArrayList<>();

            for (int j = i; j < reservations.size(); j++) {
                if (dejaPris[j]) continue;

                Reservation r = reservations.get(j);
                LocalDateTime h = r.getDateHeureArrivee();

                boolean dansFenetre = !h.isBefore(debut) && !h.isAfter(fin);
                if (dansFenetre) {
                    dejaPris[j] = true;
                    list.add(convertirReservation(r));
                }
            }

            groupes.add(new GroupeDTO(debut, fin, list));
        }

        return groupes;
    }

    private ReservationDTO convertirReservation(Reservation r) {
        String hotelNom = (r.getHotel() != null) ? r.getHotel().getNom() : null;
        return new ReservationDTO(
                r.getId(),
                r.getNom(),
                r.getPrenom(),
                r.getNbrpersonnes(),
                r.getDateHeureArrivee(),
                hotelNom
        );
    }
}
