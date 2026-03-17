package com.expense.backend.expense.dto;

import jakarta.validation.constraints.NotEmpty;

import java.util.List;
import java.util.UUID;

public record BatchDeleteRequest(
        @NotEmpty(message = "ids are required") List<UUID> ids
) {
}
