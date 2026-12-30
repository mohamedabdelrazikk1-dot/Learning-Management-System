package com.ROUTE.LMS_SERVICE.DTOs;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record GradeSubmissionRequest(

        @NotNull
        @DecimalMin(value = "0.0", message = "Score cannot be negative")
        BigDecimal score,

        @NotBlank(message = "Feedback is required")
        String feedback

) {
}