package com.reservation.event.repository;

import com.reservation.event.entity.Activity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ActivityRepository extends JpaRepository<Activity, Long> {
    Optional<Activity> findByIdAndHotelId(Long id, Long hotelId);
    List<Activity> findAllByHotelId(Long hotelId);
}