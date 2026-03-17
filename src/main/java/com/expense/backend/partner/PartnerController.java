package com.expense.backend.partner;

import com.expense.backend.partner.dto.PartnerRequest;
import com.expense.backend.partner.dto.PartnerResponse;
import com.expense.backend.security.AuthenticatedUserFacade;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/partners")
public class PartnerController {

    private final PartnerService partnerService;
    private final AuthenticatedUserFacade authenticatedUserFacade;

    public PartnerController(PartnerService partnerService, AuthenticatedUserFacade authenticatedUserFacade) {
        this.partnerService = partnerService;
        this.authenticatedUserFacade = authenticatedUserFacade;
    }

    @GetMapping
    public List<PartnerResponse> list() {
        return partnerService.list(authenticatedUserFacade.requiredUserId());
    }

    @PostMapping
    public PartnerResponse create(@Valid @RequestBody PartnerRequest request) {
        return partnerService.create(authenticatedUserFacade.requiredUserId(), request);
    }

    @PutMapping("/{id}")
    public PartnerResponse update(@PathVariable UUID id, @Valid @RequestBody PartnerRequest request) {
        return partnerService.update(authenticatedUserFacade.requiredUserId(), id, request);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable UUID id) {
        partnerService.delete(authenticatedUserFacade.requiredUserId(), id);
    }
}
