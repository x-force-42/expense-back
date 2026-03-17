package com.expense.backend.partner;

import com.expense.backend.common.exception.NotFoundException;
import com.expense.backend.domain.model.Partner;
import com.expense.backend.domain.model.UserAccount;
import com.expense.backend.domain.repository.PartnerRepository;
import com.expense.backend.domain.repository.UserAccountRepository;
import com.expense.backend.partner.dto.PartnerRequest;
import com.expense.backend.partner.dto.PartnerResponse;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class PartnerService {

    private final PartnerRepository partnerRepository;
    private final UserAccountRepository userAccountRepository;

    public PartnerService(PartnerRepository partnerRepository, UserAccountRepository userAccountRepository) {
        this.partnerRepository = partnerRepository;
        this.userAccountRepository = userAccountRepository;
    }

    @Transactional
    public PartnerResponse create(UUID userId, PartnerRequest request) {
        UserAccount user = userAccountRepository.findById(userId)
                .orElseThrow(() -> new NotFoundException("User not found"));
        Partner partner = partnerRepository.save(new Partner(user, request.name()));
        return toResponse(partner);
    }

    @Transactional
    public PartnerResponse update(UUID userId, UUID partnerId, PartnerRequest request) {
        Partner partner = partnerRepository.findByIdAndUserId(partnerId, userId)
                .orElseThrow(() -> new NotFoundException("Partner not found"));
        partner.update(request.name());
        return toResponse(partner);
    }

    @Transactional
    public void delete(UUID userId, UUID partnerId) {
        Partner partner = partnerRepository.findByIdAndUserId(partnerId, userId)
                .orElseThrow(() -> new NotFoundException("Partner not found"));
        partnerRepository.delete(partner);
    }

    @Transactional
    public List<PartnerResponse> list(UUID userId) {
        return partnerRepository.findAllByUserIdOrderByNameAsc(userId)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    private PartnerResponse toResponse(Partner partner) {
        return new PartnerResponse(partner.getId(), partner.getName());
    }
}
