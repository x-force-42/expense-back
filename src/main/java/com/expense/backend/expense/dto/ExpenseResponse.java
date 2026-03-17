package com.expense.backend.expense.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

public record ExpenseResponse(
        UUID id,
        LocalDate date,
        BigDecimal value,
        UUID categoryId,
        String categoryName,
        UUID partnerId,
        String partnerName,
        String description,
        String createdAt
) {
}
