package uce.edu.web.auth.interfaces;

import io.quarkus.runtime.annotations.RegisterForReflection;

@RegisterForReflection
public record TokenResponse(String accessToken, long expiresAt, String role) {
}