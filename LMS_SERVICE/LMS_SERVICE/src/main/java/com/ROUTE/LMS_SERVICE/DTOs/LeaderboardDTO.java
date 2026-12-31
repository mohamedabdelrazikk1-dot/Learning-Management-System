package com.ROUTE.LMS_SERVICE.DTOs;


import java.math.BigDecimal;

public record LeaderboardDTO(
        String studentName,
        BigDecimal finalGrade
) {


}