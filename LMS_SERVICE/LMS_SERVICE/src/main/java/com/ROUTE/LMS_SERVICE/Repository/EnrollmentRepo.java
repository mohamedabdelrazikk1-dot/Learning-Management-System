package com.ROUTE.LMS_SERVICE.Repository;

import com.ROUTE.LMS_SERVICE.Entity.Enrollment;
import com.ROUTE.LMS_SERVICE.Enums.EnrollmentStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface EnrollmentRepo extends JpaRepository<Enrollment,Long> {

    boolean existsByStudent_IdAndCohort_Id(
            Long studentId,
            Long cohortId
    );


    boolean existsByStudent_IdAndCohort_Course_IdAndEnrollmentStatus(
            Long studentId,
            Long courseId,
            EnrollmentStatus status
    );

    long countByCohort_IdAndEnrollmentStatus(
            Long cohortId,
            EnrollmentStatus status
    );
  boolean  existsByStudent_IdAndCohort_IdAndEnrollmentStatus(long studentId, long cohortId, EnrollmentStatus status);




    Optional< List<Enrollment>> findByStudent_Id(long studentId);
    List<Enrollment>findByCohort_IdAndEnrollmentStatus(long CohortId, EnrollmentStatus status);
    List<Enrollment> findByCohort_Id(long CohortId);


}


