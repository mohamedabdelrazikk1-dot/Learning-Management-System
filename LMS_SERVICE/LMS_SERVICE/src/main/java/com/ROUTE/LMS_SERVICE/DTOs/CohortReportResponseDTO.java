package com.ROUTE.LMS_SERVICE.DTOs;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CohortReportResponseDTO {

    private Long cohortId;
    private String courseTitle;
    private String cohortName;
    private Long enrolledCount;
    private Long passedCount;
    private BigDecimal averageFinalGrade;
}