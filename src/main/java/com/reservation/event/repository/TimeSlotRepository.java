package com.reservation.event.repository;

import com.reservation.event.entity.TimeSlot;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;

public interface TimeSlotRepository extends JpaRepository<TimeSlot, Long> {

    @Query("SELECT ts FROM TimeSlot ts WHERE ts.activity.id = :activityId AND ts.availableSpots > 0 AND ts.startTime > :now ORDER BY ts.startTime ASC")
    List<TimeSlot> findAvailable(@Param("activityId") Long activityId, @Param("now") LocalDateTime now);
}
