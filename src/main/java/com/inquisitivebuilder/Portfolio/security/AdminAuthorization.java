package com.inquisitivebuilder.Portfolio.security;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Component;

@Component
public class AdminAuthorization {
    private final String adminClerkUserId;

    public AdminAuthorization(@Value("${portfolio.security.admin-clerk-user-id}") String adminClerkUserId) {
        this.adminClerkUserId = adminClerkUserId;
    }

    public void requireAdmin(@AuthenticationPrincipal Jwt jwt) {
        if (jwt == null || adminClerkUserId.isBlank() || !adminClerkUserId.equals(jwt.getSubject())) {
            throw new AccessDeniedException("Administrator access is required");
        }
    }
}
