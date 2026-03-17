package com.expense.backend.auth.dto;

import java.util.UUID;

public record AuthResponse(
        String accessToken,
        String tokenType,
        UserProfile user
) {
    public record UserProfile(
            UUID id,
            String email,
            String name,
            String pictureUrl
    ) {}
}
