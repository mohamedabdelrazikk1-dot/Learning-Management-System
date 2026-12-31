package com.ROUTE.LMS_SERVICE.DTOs;

import java.time.LocalDateTime;

public record CreateInstructorResponse(
        Long id,
        String name,
        String email,
        String phone,
        LocalDateTime createdAt
) {}