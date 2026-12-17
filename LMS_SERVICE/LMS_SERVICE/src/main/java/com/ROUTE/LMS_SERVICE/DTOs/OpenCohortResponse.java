package com.ROUTE.LMS_SERVICE.DTOs;

import java.time.LocalDateTime;

public record OpenCohortResponse(


        String name ,
        LocalDateTime startDate,
        long courseId,
        LocalDateTime endData


) {
}
