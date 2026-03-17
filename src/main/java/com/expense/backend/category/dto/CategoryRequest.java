package com.expense.backend.category.dto;

import jakarta.validation.constraints.NotBlank;

public record CategoryRequest(
        @NotBlank(message = "name is required") String name,
        @NotBlank(message = "color is required") String color,
        @NotBlank(message = "icon is required") String icon
) {
}
