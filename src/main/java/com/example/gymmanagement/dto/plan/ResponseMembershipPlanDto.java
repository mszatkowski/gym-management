package com.example.gymmanagement.dto.plan;

import com.example.gymmanagement.entity.PlanType;

import java.math.BigDecimal;
import java.util.Currency;

public record ResponseMembershipPlanDto(
        Long id,
        String name,
        PlanType planType,
        Integer durationMonths,
        BigDecimal price,
        Currency currency,
        Integer maxMembers
) {
}
