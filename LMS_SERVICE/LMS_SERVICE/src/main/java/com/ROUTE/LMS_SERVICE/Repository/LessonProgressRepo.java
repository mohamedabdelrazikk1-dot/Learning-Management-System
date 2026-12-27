package com.ROUTE.LMS_SERVICE.Repository;

import com.ROUTE.LMS_SERVICE.Entity.LessonProgress;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;

public interface LessonProgressRepo extends JpaRepository<LessonProgress, Long> {

    long countByEnrollment_Id(long studentId);
}
