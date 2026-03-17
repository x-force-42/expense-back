package com.expense.backend.dashboard;

import com.expense.backend.dashboard.dto.CategoryTotalResponse;
import com.expense.backend.dashboard.dto.DashboardSummaryResponse;
import com.expense.backend.domain.model.Expense;
import com.expense.backend.domain.repository.ExpenseRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class DashboardService {

    private final ExpenseRepository expenseRepository;

    public DashboardService(ExpenseRepository expenseRepository) {
        this.expenseRepository = expenseRepository;
    }

    @Transactional
    public DashboardSummaryResponse summary(UUID userId) {
        List<Expense> expenses = expenseRepository.findAllByUserIdOrderByExpenseDateDescCreatedAtDesc(userId);

        BigDecimal total = expenses.stream()
                .map(Expense::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        LocalDate firstDay = LocalDate.now().withDayOfMonth(1);
        LocalDate lastDay = firstDay.plusMonths(1).minusDays(1);

        BigDecimal currentMonth = expenses.stream()
                .filter(expense -> !expense.getExpenseDate().isBefore(firstDay) && !expense.getExpenseDate().isAfter(lastDay))
                .map(Expense::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        Map<String, BigDecimal> byCategory = expenses.stream().collect(
                Collectors.groupingBy(expense -> expense.getCategory().getName(),
                        Collectors.reducing(BigDecimal.ZERO, Expense::getAmount, BigDecimal::add))
        );

        List<CategoryTotalResponse> categoryTotals = byCategory.entrySet().stream()
                .map(entry -> new CategoryTotalResponse(entry.getKey(), entry.getValue()))
                .toList();

        return new DashboardSummaryResponse(total, currentMonth, expenses.size(), categoryTotals);
    }
}
