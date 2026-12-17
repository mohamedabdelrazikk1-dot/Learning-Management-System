package com.ROUTE.LMS_SERVICE.DTOs;

import com.ROUTE.LMS_SERVICE.Enums.CourseStatus;

import java.time.LocalDateTime;

public record ArchiveCourseResponse(


        long courseId,
        String courseTitle,
        LocalDateTime UpdatedAt,
        CourseStatus status
) {
}
