package com.ROUTE.LMS_SERVICE.DTOs;

import com.ROUTE.LMS_SERVICE.Enums.CourseLevel;
import com.ROUTE.LMS_SERVICE.Enums.CourseStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;
import java.util.Set;

public record UpdateCourseRequest(

        @NotBlank
        @Size(min = 3, max = 150)
        String title,

        @NotBlank
        String description,

        @NotNull
        CourseLevel level,

        Long prerequisiteId,

        @NotNull
        Set<@NotBlank @Size(max = 100) String> tagNames,
        @NotNull
        LocalDateTime updatedAt,
        @NotNull CourseStatus courseStatus

) {
}
