package com.ROUTE.LMS_SERVICE.Repository;

import com.ROUTE.LMS_SERVICE.Entity.Submission;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;

public interface SubmissionRepo extends JpaRepository<Submission, Long> {
    boolean existsByAssignment_IdAndStudent_Id(long assignmentId, long studentId);
}
