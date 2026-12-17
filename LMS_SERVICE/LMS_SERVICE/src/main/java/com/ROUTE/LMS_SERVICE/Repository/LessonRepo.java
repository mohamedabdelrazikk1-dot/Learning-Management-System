package com.ROUTE.LMS_SERVICE.Repository;

import com.ROUTE.LMS_SERVICE.Entity.Lessons;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LessonRepo  extends JpaRepository<Lessons, Long> {
    boolean existsByCourse_IdAndOrderIndex(Long id, Integer orderIndex);
}
