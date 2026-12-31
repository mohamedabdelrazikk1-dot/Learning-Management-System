package com.ROUTE.LMS_SERVICE.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.Immutable;

import java.math.BigDecimal;

@Entity
@Immutable
@Table(name = "COHORT_REPORT_VIEW")
@Getter
@NoArgsConstructor
public class CohortReport {

    @Id
    @Column(name = "COHORT_ID")
    private Long cohortId;

    @Column(name = "COURSE_TITLE")
    private String courseTitle;

    @Column(name = "COHORT_NAME")
    private String cohortName;

    @Column(name = "ENROLLED_COUNT")
    private Long enrolledCount;

    @Column(name = "PASSED_COUNT")
    private Long passedCount;

    @Column(name = "AVERAGE_FINAL_GRADE")
    private BigDecimal averageFinalGrade;
}