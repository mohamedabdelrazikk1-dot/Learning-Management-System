package com.ROUTE.LMS_SERVICE.DTOs;

import com.ROUTE.LMS_SERVICE.Enums.SubmissionStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record SubmitAssignmentResponse(

        Long assignmentId,
        Long studentId,
        String content,
        LocalDateTime submittedAt,
        Boolean late,
        SubmissionStatus status
) {
}
