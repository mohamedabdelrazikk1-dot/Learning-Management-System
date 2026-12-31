package com.ROUTE.LMS_SERVICE.DTOs;

import com.ROUTE.LMS_SERVICE.Enums.UserRole;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

public record CreateInstructorRequest(
        @NotBlank
        String name,
        @NotBlank
        @Email
        String email,
        @NotBlank
        String password,
        String phone,
        @NotNull
        UserRole role,

        LocalDateTime createdAt

) {
}
