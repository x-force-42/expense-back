package com.expense.backend.dashboard.dto;

import java.math.BigDecimal;
import java.util.List;

public record DashboardSummaryResponse(
        BigDecimal totalAmount,
        BigDecimal currentMonthAmount,
        long expenseCount,
        List<CategoryTotalResponse> byCategory
) {
}
