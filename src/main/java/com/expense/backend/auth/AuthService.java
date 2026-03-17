package com.expense.backend.auth;

import com.expense.backend.auth.dto.AuthResponse;
import com.expense.backend.domain.model.UserAccount;
import com.expense.backend.domain.repository.UserAccountRepository;
import com.expense.backend.security.JwtService;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.Set;

@Service
public class AuthService {

    private static final Set<String> ALLOWED_ISSUERS = Set.of("accounts.google.com", "https://accounts.google.com");

    private final UserAccountRepository userAccountRepository;
    private final JwtService jwtService;
    private final PasswordEncoder passwordEncoder;
    private final RestClient restClient;
    private final String googleClientId;

    public AuthService(UserAccountRepository userAccountRepository,
                       JwtService jwtService,
                       PasswordEncoder passwordEncoder,
                       @Value("${app.google.client-id}") String googleClientId) {
        this.userAccountRepository = userAccountRepository;
        this.jwtService = jwtService;
        this.passwordEncoder = passwordEncoder;
        this.googleClientId = googleClientId;
        this.restClient = RestClient.builder().baseUrl("https://oauth2.googleapis.com").build();
    }

    @Transactional
    public AuthResponse authenticateWithGoogle(String idToken) {
        GoogleTokenInfo tokenInfo = restClient.get()
                .uri(uriBuilder -> uriBuilder.path("/tokeninfo").queryParam("id_token", idToken).build())
                .retrieve()
                .body(GoogleTokenInfo.class);

        if (tokenInfo == null || !googleClientId.equals(tokenInfo.aud()) || !ALLOWED_ISSUERS.contains(tokenInfo.iss())) {
            throw new SecurityException("Invalid Google token");
        }
        if (!"true".equalsIgnoreCase(tokenInfo.emailVerified())) {
            throw new SecurityException("Google account email is not verified");
        }

        UserAccount user = userAccountRepository.findByGoogleSub(tokenInfo.sub())
                .map(existing -> {
                    existing.syncProfile(tokenInfo.email(), tokenInfo.name(), tokenInfo.picture());
                    return existing;
                })
                .orElseGet(() -> new UserAccount(tokenInfo.sub(), tokenInfo.email(), tokenInfo.name(), tokenInfo.picture()));

        UserAccount savedUser = userAccountRepository.save(user);
        String jwt = jwtService.generateToken(savedUser);

        return buildAuthResponse(savedUser, jwt);
    }

    @Transactional
    public AuthResponse register(String name, String email, String password) {
        if (userAccountRepository.findByEmail(email).isPresent()) {
            throw new IllegalArgumentException("Email already in use");
        }

        String hash = passwordEncoder.encode(password);
        UserAccount user = new UserAccount(email, name, hash);
        UserAccount savedUser = userAccountRepository.save(user);
        String jwt = jwtService.generateToken(savedUser);

        return buildAuthResponse(savedUser, jwt);
    }

    public AuthResponse login(String email, String password) {
        UserAccount user = userAccountRepository.findByEmail(email)
                .orElseThrow(() -> new SecurityException("Invalid credentials"));

        if (user.getPasswordHash() == null || !passwordEncoder.matches(password, user.getPasswordHash())) {
            throw new SecurityException("Invalid credentials");
        }

        String jwt = jwtService.generateToken(user);
        return buildAuthResponse(user, jwt);
    }

    private AuthResponse buildAuthResponse(UserAccount user, String jwt) {
        return new AuthResponse(
                jwt,
                "Bearer",
                new AuthResponse.UserProfile(
                        user.getId(),
                        user.getEmail(),
                        user.getName(),
                        user.getPictureUrl()
                )
        );
    }

    private record GoogleTokenInfo(
            String aud,
            String iss,
            String sub,
            String email,
            @JsonProperty("email_verified") String emailVerified,
            String name,
            String picture
    ) {
    }
}
