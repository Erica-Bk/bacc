package com.example.repository;

import com.example.entity.Distance;
import com.example.entity.Hotel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface DistanceRepository extends JpaRepository<Distance, Integer> {
    Optional<Distance> findByHotel1AndHotel2(Hotel hotel1, Hotel hotel2);
}
