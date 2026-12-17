package com.ROUTE.LMS_SERVICE.DTOs;


import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;
public record OpenCohortRequest(





        @NotNull
        String name ,
        @NotNull
        LocalDateTime startDate,
        @NotNull
        long courseId,
        @NotNull
        LocalDateTime endData,
        @Min(1)
        int capacity




) {
}
