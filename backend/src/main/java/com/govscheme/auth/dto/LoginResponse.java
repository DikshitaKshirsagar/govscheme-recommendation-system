package com.govscheme.auth.dto;

import java.time.Instant;

public record LoginResponse(String token, Instant expiresAt) {
}