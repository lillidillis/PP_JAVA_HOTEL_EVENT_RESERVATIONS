package com.reservation.event.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record HotelRequest(
        @NotBlank(message = "Hotel name is required")
        String name,

        @NotBlank(message = "City is required")
        String city,

        @NotBlank(message = "Email is required")
        @Email(message = "Invalid email format")
        String email
) {
}
