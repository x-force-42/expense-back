package com.expense.backend.domain.repository;

import com.expense.backend.domain.model.Expense;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ExpenseRepository extends JpaRepository<Expense, UUID> {
    List<Expense> findAllByUserIdOrderByExpenseDateDescCreatedAtDesc(UUID userId);
    Optional<Expense> findByIdAndUserId(UUID id, UUID userId);
    List<Expense> findAllByUserIdAndExpenseDateBetween(UUID userId, LocalDate startDate, LocalDate endDate);
}
