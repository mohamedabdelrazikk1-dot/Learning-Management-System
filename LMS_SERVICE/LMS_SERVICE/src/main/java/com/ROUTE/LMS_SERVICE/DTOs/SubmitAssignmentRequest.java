package com.ROUTE.LMS_SERVICE.DTOs;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record SubmitAssignmentRequest(

        @NotBlank(message = "Submission content is required")
        @Size(max = 10000, message = "Content must not exceed 10000 characters")
        String content

) {
}