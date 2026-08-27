package com.example.gymmanagement.dto;

import java.math.BigDecimal;
import java.util.Currency;

public record RevenueReportDto(
        String gymName,
        BigDecimal totalRevenue,
        Currency currency
) {
}
