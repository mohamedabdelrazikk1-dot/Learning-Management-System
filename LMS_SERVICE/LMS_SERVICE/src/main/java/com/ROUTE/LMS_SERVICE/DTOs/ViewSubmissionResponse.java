package com.ROUTE.LMS_SERVICE.DTOs;

import com.ROUTE.LMS_SERVICE.Enums.SubmissionStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record ViewSubmissionResponse(

        long student_id,
        String studentName,
        String content,
        String AssignmentName,
        LocalDateTime submittedAt,

        String feedback,
        SubmissionStatus submissionStatus,
        BigDecimal finalScore


) {
}
