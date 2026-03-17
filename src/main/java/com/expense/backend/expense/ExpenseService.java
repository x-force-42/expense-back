package com.expense.backend.expense;

import com.expense.backend.common.exception.NotFoundException;
import com.expense.backend.domain.model.Category;
import com.expense.backend.domain.model.Expense;
import com.expense.backend.domain.model.Partner;
import com.expense.backend.domain.model.UserAccount;
import com.expense.backend.domain.repository.CategoryRepository;
import com.expense.backend.domain.repository.ExpenseRepository;
import com.expense.backend.domain.repository.PartnerRepository;
import com.expense.backend.domain.repository.UserAccountRepository;
import com.expense.backend.expense.dto.ExpenseRequest;
import com.expense.backend.expense.dto.ExpenseResponse;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class ExpenseService {

    private final ExpenseRepository expenseRepository;
    private final CategoryRepository categoryRepository;
    private final PartnerRepository partnerRepository;
    private final UserAccountRepository userAccountRepository;

    public ExpenseService(ExpenseRepository expenseRepository,
                          CategoryRepository categoryRepository,
                          PartnerRepository partnerRepository,
                          UserAccountRepository userAccountRepository) {
        this.expenseRepository = expenseRepository;
        this.categoryRepository = categoryRepository;
        this.partnerRepository = partnerRepository;
        this.userAccountRepository = userAccountRepository;
    }

    @Transactional
    public List<ExpenseResponse> list(UUID userId) {
        return expenseRepository.findAllByUserIdOrderByExpenseDateDescCreatedAtDesc(userId)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional
    public ExpenseResponse create(UUID userId, ExpenseRequest request) {
        UserAccount user = userAccountRepository.findById(userId)
                .orElseThrow(() -> new NotFoundException("User not found"));
        Category category = categoryRepository.findByIdAndUserId(request.categoryId(), userId)
                .orElseThrow(() -> new NotFoundException("Category not found"));
        Partner partner = loadPartner(userId, request.partnerId());
        Expense expense = expenseRepository.save(new Expense(user, category, partner, request.date(), request.value(), request.description()));
        return toResponse(expense);
    }

    @Transactional
    public ExpenseResponse update(UUID userId, UUID expenseId, ExpenseRequest request) {
        Expense expense = expenseRepository.findByIdAndUserId(expenseId, userId)
                .orElseThrow(() -> new NotFoundException("Expense not found"));
        Category category = categoryRepository.findByIdAndUserId(request.categoryId(), userId)
                .orElseThrow(() -> new NotFoundException("Category not found"));
        Partner partner = loadPartner(userId, request.partnerId());
        expense.update(category, partner, request.date(), request.value(), request.description());
        return toResponse(expense);
    }

    @Transactional
    public void delete(UUID userId, UUID expenseId) {
        Expense expense = expenseRepository.findByIdAndUserId(expenseId, userId)
                .orElseThrow(() -> new NotFoundException("Expense not found"));
        expenseRepository.delete(expense);
    }

    @Transactional
    public void deleteBatch(UUID userId, List<UUID> ids) {
        ids.forEach(id -> delete(userId, id));
    }

    @Transactional
    public List<ExpenseResponse> importBatch(UUID userId, List<ExpenseRequest> requests) {
        return requests.stream().map(req -> create(userId, req)).toList();
    }

    @Transactional
    public List<ExpenseResponse> exportAll(UUID userId) {
        return list(userId);
    }

    private Partner loadPartner(UUID userId, UUID partnerId) {
        if (partnerId == null) {
            return null;
        }
        return partnerRepository.findByIdAndUserId(partnerId, userId)
                .orElseThrow(() -> new NotFoundException("Partner not found"));
    }

    private ExpenseResponse toResponse(Expense expense) {
        return new ExpenseResponse(
                expense.getId(),
                expense.getExpenseDate(),
                expense.getAmount(),
                expense.getCategory().getId(),
                expense.getCategory().getName(),
                expense.getPartner() != null ? expense.getPartner().getId() : null,
                expense.getPartner() != null ? expense.getPartner().getName() : null,
                expense.getDescription(),
                expense.getCreatedAt().toString()
        );
    }
}
