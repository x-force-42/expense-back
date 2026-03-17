package com.expense.backend.domain.repository;

import com.expense.backend.domain.model.UserAccount;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface UserAccountRepository extends JpaRepository<UserAccount, UUID> {
    Optional<UserAccount> findByGoogleSub(String googleSub);
    Optional<UserAccount> findByEmail(String email);
}
