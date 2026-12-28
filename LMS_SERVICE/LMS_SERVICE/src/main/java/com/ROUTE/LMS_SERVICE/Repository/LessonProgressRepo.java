package com.ROUTE.LMS_SERVICE.Repository;

import com.ROUTE.LMS_SERVICE.Entity.LessonProgress;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;

import java.util.Optional;

public interface LessonProgressRepo extends JpaRepository<LessonProgress, Long> {

    long countByEnrollment_Id(long studentId);
    Optional<LessonProgress> findByEnrollment_IdAndLesson_Id(long enrollmentId,Long lessonId);
}
