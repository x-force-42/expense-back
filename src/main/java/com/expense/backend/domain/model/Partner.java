package com.expense.backend.domain.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "partners")
public class Partner extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    private UserAccount user;

    @Column(nullable = false, length = 160)
    private String name;

    protected Partner() {
    }

    public Partner(UserAccount user, String name) {
        this.user = user;
        this.name = name;
    }

    public UserAccount getUser() {
        return user;
    }

    public String getName() {
        return name;
    }

    public void update(String name) {
        this.name = name;
    }
}
