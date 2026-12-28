package com.ROUTE.LMS_SERVICE.DTOs;

import com.ROUTE.LMS_SERVICE.Enums.LatePolicy;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record CreateAssignmentResponse(

        Long id,

        String title,

        String description,

        BigDecimal maxScore,

        LocalDateTime deadline,

        LatePolicy latePolicy,

        BigDecimal penaltyPercent,

        Long cohortId



) {}