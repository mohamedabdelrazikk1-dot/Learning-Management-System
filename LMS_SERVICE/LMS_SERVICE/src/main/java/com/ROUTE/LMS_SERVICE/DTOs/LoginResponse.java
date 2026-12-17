package com.ROUTE.LMS_SERVICE.DTOs;

public record LoginResponse(
        String accessToken,
        String tokenType,
        long expiresInSeconds
) {}