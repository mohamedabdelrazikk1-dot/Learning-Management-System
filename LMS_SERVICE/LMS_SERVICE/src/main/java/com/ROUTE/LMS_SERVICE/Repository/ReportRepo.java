package com.ROUTE.LMS_SERVICE.Repository;

import com.ROUTE.LMS_SERVICE.Entity.CohortReport;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ReportRepo extends JpaRepository<CohortReport,Long> {

    @Query(
            nativeQuery = true,
            value = """
    SELECT *
    FROM COHORT_REPORT_VIEW
    WHERE ENROLLED_COUNT >= :minEnrollments
    ORDER BY AVERAGE_FINAL_GRADE DESC
"""
    )
    List<CohortReport> findReports(@Param("minEnrollments") long minEnrollments);
}
