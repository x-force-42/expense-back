package com.expense.backend.expense.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

public record ExpenseRequest(
        @NotNull(message = "date is required") LocalDate date,
        @NotNull(message = "value is required") @DecimalMin(value = "0.01", message = "value must be greater than zero") BigDecimal value,
        @NotNull(message = "categoryId is required") UUID categoryId,
        UUID partnerId,
        @NotBlank(message = "description is required") String description
) {
}
