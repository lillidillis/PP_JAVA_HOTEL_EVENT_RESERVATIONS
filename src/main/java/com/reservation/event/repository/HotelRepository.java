package com.reservation.event.repository;

import com.reservation.event.entity.Hotel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HotelRepository extends JpaRepository<Hotel, Long> {
    boolean existsByEmail(String email);
}
