package com.expense.backend.security;

import com.expense.backend.domain.model.UserAccount;
import org.junit.jupiter.api.Test;
import org.springframework.test.util.ReflectionTestUtils;

import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

class JwtServiceTest {

    @Test
    void shouldGenerateAndParseToken() {
        JwtService jwtService = new JwtService("test-secret-key-with-more-than-thirty-two-characters", 3600);
        UserAccount user = new UserAccount("google-sub", "user@mail.com", "User", null);
        UUID userId = UUID.randomUUID();
        ReflectionTestUtils.setField(user, "id", userId);

        String token = jwtService.generateToken(user);

        assertThat(token).isNotBlank();
        UUID extracted = jwtService.extractUserId(token);
        assertThat(extracted).isEqualTo(userId);
        assertThat(jwtService.isValid(token)).isTrue();
    }
}
