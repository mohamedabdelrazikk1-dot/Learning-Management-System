package com.ROUTE.LMS_SERVICE.DTOs;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record LessonProgressResponse(
        Long id,
        Long enrollmentId,
        Long lessonId,
        LocalDateTime completedAt,
        String progressPercentage
) {}