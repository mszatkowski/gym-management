package com.example.gymmanagement.dto.gym;

public record ResponseGymDto(
        Long id,
        String name,
        String address,
        String phoneNumber
) {
}
