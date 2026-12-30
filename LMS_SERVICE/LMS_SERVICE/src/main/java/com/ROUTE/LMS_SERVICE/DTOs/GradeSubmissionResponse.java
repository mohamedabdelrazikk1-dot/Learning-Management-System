package com.ROUTE.LMS_SERVICE.DTOs;

import java.math.BigDecimal;

public record GradeSubmissionResponse(
        Long submissionId,
        BigDecimal score,
        BigDecimal finalScore,
        String feedback
) {
}