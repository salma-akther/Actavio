package com.actavio.actavio.auth.dto;

public record SignUpRequest(
        String username,
        String email,
        String password
) {}

