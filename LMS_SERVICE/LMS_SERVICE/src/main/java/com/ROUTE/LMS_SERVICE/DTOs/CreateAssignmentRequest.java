package com.ROUTE.LMS_SERVICE.DTOs;

import com.ROUTE.LMS_SERVICE.Enums.LatePolicy;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record CreateAssignmentRequest(

        @NotBlank
        @Size(min = 3, max = 150)
        String title,

        @NotBlank
        String description,

        @NotNull
        @DecimalMin(value = "0.01")
        BigDecimal maxScore,

        @NotNull
        LocalDateTime dueAt,

        @NotNull
        LatePolicy latePolicy,

        @DecimalMin("0.0")
        @DecimalMax("100.0")
        BigDecimal penaltyPercent

) {}