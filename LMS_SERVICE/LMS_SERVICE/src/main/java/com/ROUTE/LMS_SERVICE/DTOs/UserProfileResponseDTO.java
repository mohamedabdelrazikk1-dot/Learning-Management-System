package com.ROUTE.LMS_SERVICE.DTOs;

import com.ROUTE.LMS_SERVICE.Enums.UserRole;

public record UserProfileResponseDTO(
        Long id,
        String fullName,
        String email,
        UserRole role
) {}