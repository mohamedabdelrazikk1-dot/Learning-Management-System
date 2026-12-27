package com.ROUTE.LMS_SERVICE.DTOs;

import com.ROUTE.LMS_SERVICE.Enums.EnrollmentStatus;

import java.time.LocalDateTime;

public record EnrollmentResponse(

        String message ,
        long cohort_id ,
        LocalDateTime start_date ,
        LocalDateTime endDate,
        EnrollmentStatus EnrollmentStatus,
        long StudentID,
        String studentName

) {
}
