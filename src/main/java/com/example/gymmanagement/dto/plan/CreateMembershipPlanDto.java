package com.example.gymmanagement.dto.plan;

import com.example.gymmanagement.entity.PlanType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

import java.math.BigDecimal;
import java.util.Currency;

public record CreateMembershipPlanDto(
        @NotBlank(message = "Plan name is required")
        String name,

        @NotNull(message = "Plan type is required")
        PlanType planType,

        @NotNull(message = "Duration months is required")
        @Positive(message = "Duration months must be greater than zero")
        Integer durationMonths,

        @NotNull(message = "Price is required")
        @PositiveOrZero(message = "Price must be greater than or equal to zero")
        BigDecimal price,

        @NotNull(message = "Currency is required")
        Currency currency,

        @NotNull(message = "Max members is required")
        @Positive(message = "Max members must be greater than zero")
        Integer maxMembers
) {
}
