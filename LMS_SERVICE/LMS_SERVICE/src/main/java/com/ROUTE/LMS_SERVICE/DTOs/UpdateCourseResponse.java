package com.ROUTE.LMS_SERVICE.DTOs;

import com.ROUTE.LMS_SERVICE.Enums.CourseLevel;
import com.ROUTE.LMS_SERVICE.Enums.CourseStatus;
import lombok.Builder;

import java.time.LocalDateTime;
import java.util.Set;
@Builder
public record UpdateCourseResponse(

        Long id,
        String title,
        String description,
        CourseLevel level,
        CourseStatus status,
        Set<String> tags,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
}
