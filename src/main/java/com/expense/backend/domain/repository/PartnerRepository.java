package com.expense.backend.domain.repository;

import com.expense.backend.domain.model.Partner;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface PartnerRepository extends JpaRepository<Partner, UUID> {
    List<Partner> findAllByUserIdOrderByNameAsc(UUID userId);
    Optional<Partner> findByIdAndUserId(UUID id, UUID userId);
}
