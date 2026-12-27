package com.ROUTE.LMS_SERVICE.Repository;

import com.ROUTE.LMS_SERVICE.Entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CourseRepo extends JpaRepository<Course,Long> {

    Boolean existsByTitleIgnoreCase(String title);
    Boolean existsByTitleIgnoreCaseAndIdNot(String title,Long id);

}
