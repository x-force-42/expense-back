package com.expense.backend.domain.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "expenses")
public class Expense extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    private UserAccount user;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "category_id", nullable = false)
    private Category category;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "partner_id")
    private Partner partner;

    @Column(name = "expense_date", nullable = false)
    private LocalDate expenseDate;

    @Column(name = "amount", nullable = false, precision = 12, scale = 2)
    private BigDecimal amount;

    @Column(nullable = false)
    private String description;

    protected Expense() {
    }

    public Expense(UserAccount user, Category category, Partner partner, LocalDate expenseDate, BigDecimal amount, String description) {
        this.user = user;
        this.category = category;
        this.partner = partner;
        this.expenseDate = expenseDate;
        this.amount = amount;
        this.description = description;
    }

    public UserAccount getUser() {
        return user;
    }

    public Category getCategory() {
        return category;
    }

    public Partner getPartner() {
        return partner;
    }

    public LocalDate getExpenseDate() {
        return expenseDate;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public String getDescription() {
        return description;
    }

    public void update(Category category, Partner partner, LocalDate expenseDate, BigDecimal amount, String description) {
        this.category = category;
        this.partner = partner;
        this.expenseDate = expenseDate;
        this.amount = amount;
        this.description = description;
    }
}
