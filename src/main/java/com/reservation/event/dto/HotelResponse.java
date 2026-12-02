package com.reservation.event.dto;

import java.time.LocalDateTime;

public record HotelResponse(
        Long id,
        String name,
        String city,
        String email,
        LocalDateTime createdAt
) {
}