package com.ROUTE.LMS_SERVICE.DTOs;

import com.ROUTE.LMS_SERVICE.Enums.EnrollmentStatus;

import java.math.BigDecimal;

public record MyEnrollmentsResponse(

        String courseTitle,
        String cohortName,
        EnrollmentStatus status,
        BigDecimal progressPercentage
) {
}
