package com.ROUTE.LMS_SERVICE.DTOs;

import com.ROUTE.LMS_SERVICE.Enums.CourseLevel;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Builder;
import java.util.Set;
@Builder
public record CreateCourseRequest(
        @NotBlank
        @Size(min = 3, max = 150)
        String title,
        @NotBlank
        String desc,
        @NotNull
        CourseLevel level,
        Long  prerequisiteId,
        Set<@NotBlank String > tagsSet










) {
}
