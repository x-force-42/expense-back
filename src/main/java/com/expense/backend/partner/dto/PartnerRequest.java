package com.expense.backend.partner.dto;

import jakarta.validation.constraints.NotBlank;

public record PartnerRequest(
        @NotBlank(message = "name is required") String name
) {
}
