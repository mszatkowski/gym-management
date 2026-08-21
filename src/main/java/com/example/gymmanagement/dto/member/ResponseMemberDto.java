package com.example.gymmanagement.dto.member;

import com.example.gymmanagement.entity.MembershipStatus;

import java.time.LocalDate;

public record ResponseMemberDto(
        Long id,
        String fullName,
        String email,
        LocalDate membershipStartDate,
        MembershipStatus membershipStatus,
        String membershipPlanName,
        String gymName
) {
}
