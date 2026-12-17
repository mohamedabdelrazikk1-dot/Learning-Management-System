package com.ROUTE.LMS_SERVICE.DTOs;

import com.ROUTE.LMS_SERVICE.Entity.Course;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record AddLessonRequest(
        @NotBlank
        String title ,
        @NotBlank
        String lessonContent,
        @NotNull
        @Min(1)
        int orderIndex,
        @NotNull
        @Min(1)
        int durationMinute

) {
}
