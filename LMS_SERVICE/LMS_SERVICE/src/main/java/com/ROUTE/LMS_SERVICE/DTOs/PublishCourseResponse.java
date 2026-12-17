package com.ROUTE.LMS_SERVICE.DTOs;

import com.ROUTE.LMS_SERVICE.Enums.CourseStatus;

import java.time.LocalDate;
import java.time.LocalDateTime;

public record PublishCourseResponse(

    long courseId,
    String courseTitle,
    LocalDateTime UpdatedAt,
    CourseStatus status


) {
}
