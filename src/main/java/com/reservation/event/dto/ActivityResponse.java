package com.reservation.event.dto;

import java.math.BigDecimal;
import java.util.List;

public record ActivityResponse(
        Long id,
        String title,
        String description,
        BigDecimal pricePerPerson,
        int durationMinutes,
        int maxCapacity,
        Long hotelId,
        List<CategoryResponse> categories
) {
}
