package com.example.repository;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.entity.Reservation;

public interface ReservationRepository extends JpaRepository<Reservation, Integer> {
    List<Reservation> findByDateHeureArriveeBetweenOrderByDateHeureArriveeAsc(
            LocalDateTime debut,
            LocalDateTime fin
    );
}
