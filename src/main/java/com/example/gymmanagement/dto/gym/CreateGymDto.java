package com.example.gymmanagement.dto.gym;

import jakarta.validation.constraints.NotBlank;

public record CreateGymDto(
        @NotBlank(message = "Gym name is required")
        String name,

        @NotBlank(message = "Address is required")
        String address,

        @NotBlank(message = "Phone number is required")
        String phoneNumber
) {
}
