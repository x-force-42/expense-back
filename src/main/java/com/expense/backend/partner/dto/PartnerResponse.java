package com.expense.backend.partner.dto;

import java.util.UUID;

public record PartnerResponse(
        UUID id,
        String name
) {
}
