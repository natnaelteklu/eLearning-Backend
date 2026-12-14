package com.elearning.service;

import java.util.Date;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.stereotype.Service;

/**
 * Tracks logged-out tokens and per-user logout timestamps so JWTs issued prior to logout are rejected.
 */
@Service
public class TokenRevocationService {

    private final Map<String, Long> revokedTokens = new ConcurrentHashMap<>();
    private final Map<String, Long> userLogoutTimestamps = new ConcurrentHashMap<>();

    public void revokeToken(String token, Date expiration) {
        if (token != null && !token.isBlank()) {
            long expMillis = expiration != null ? expiration.getTime() : System.currentTimeMillis() + 7200_000L;
            revokedTokens.put(token, expMillis);
        }
    }

    public void revokeAllForUserBefore(String username, long logoutTimeMillis) {
        if (username != null && !username.isBlank()) {
            userLogoutTimestamps.put(username.toLowerCase(), logoutTimeMillis);
        }
    }

    public boolean isTokenRevoked(String token, String username, Date issuedAt) {
        long now = System.currentTimeMillis();
        revokedTokens.entrySet().removeIf(entry -> entry.getValue() < now);

        if (token != null && revokedTokens.containsKey(token)) {
            return true;
        }
        if (username != null && issuedAt != null) {
            Long logoutAt = userLogoutTimestamps.get(username.toLowerCase());
            if (logoutAt != null && issuedAt.getTime() <= logoutAt) {
                return true;
            }
        }
        return false;
    }
}
