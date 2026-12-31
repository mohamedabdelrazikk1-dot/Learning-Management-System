package com.ROUTE.LMS_SERVICE.DTOs;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record VerifyCertificateResponse(
        String studentName,
        String courseTitle,
        BigDecimal finalGrade
  , LocalDateTime issuedDate


        ) {
}
