package com.ROUTE.LMS_SERVICE.DTOs;

import com.ROUTE.LMS_SERVICE.Entity.Course;


public record AddLessonResponse(

        String title ,
        String lessonContent,
        int orderIndex,
        int durationMinute,
        Long  courseId

) {
}
