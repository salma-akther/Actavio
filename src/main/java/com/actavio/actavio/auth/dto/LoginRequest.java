package com.actavio.actavio.auth.dto;

public record LoginRequest(
        String usernameOrEmail,
        String password
) {}

