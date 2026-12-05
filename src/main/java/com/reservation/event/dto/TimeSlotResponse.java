package com.reservation.event.dto;

import java.time.LocalDateTime;

public record TimeSlotResponse(
        Long id,
        LocalDateTime startTime,
        LocalDateTime endTime,
        int availableSpots,
        Long activityId
) {
}
