package com.reservation.event.repository;

import com.reservation.event.entity.TimeSlot;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;

public interface TimeSlotRepository extends JpaRepository<TimeSlot, Long> {

    List<TimeSlot> findAllByActivityIdOrderByStartTimeAsc(Long activityId);

    @Query("""
            SELECT s FROM TimeSlot s
            JOIN FETCH s.activity a
            WHERE a.hotel.id = :hotelId
            AND s.startTime >= :from
            AND s.startTime < :to
            AND s.availableSpots >= :minSpots
            ORDER BY s.startTime ASC
            """)
    List<TimeSlot> findAvailable(@Param("hotelId") Long hotelId,
                                 @Param("from") LocalDateTime from,
                                 @Param("to") LocalDateTime to,
                                 @Param("minSpots") int minSpots);
}
