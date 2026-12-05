package com.reservation.event.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.util.Set;

public record ActivityRequest(
        @NotBlank(message = "Activity title is required")
        String title,

        @Size(max = 1000, message = "Description must be at most 1000 characters")
        String description,

        @NotNull(message = "Price per person is required")
        @DecimalMin(value = "0.00", message = "Price must be zero or positive")
        BigDecimal pricePerPerson,

        @NotNull(message = "Duration in minutes is required")
        @Min(value = 15, message = "Duration must be at least 15 minutes")
        Integer durationMinutes,

        @NotNull(message = "Max capacity is required")
        @Min(value = 1, message = "Max capacity must be at least 1")
        Integer maxCapacity,

        @NotEmpty(message = "At least one category is required")
        Set<Long> categoryIds
) {
}