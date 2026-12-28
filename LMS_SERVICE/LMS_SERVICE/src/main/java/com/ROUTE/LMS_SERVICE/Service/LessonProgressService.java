package com.ROUTE.LMS_SERVICE.Service;

import com.ROUTE.LMS_SERVICE.DTOs.LessonProgressResponse;
import com.ROUTE.LMS_SERVICE.Entity.*;
import com.ROUTE.LMS_SERVICE.Enums.COHORTS_STATUS;
import com.ROUTE.LMS_SERVICE.Enums.EnrollmentStatus;
import com.ROUTE.LMS_SERVICE.Exceptions.ApiException;
import com.ROUTE.LMS_SERVICE.Repository.*;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Service
@AllArgsConstructor
public class LessonProgressService {

    private final EnrollmentRepo enrollmentRepo;
    private final LessonRepo lessonRepo;
    private final LessonProgressRepo lessonProgressRepo;
    private final UserREpo userREpo;

@Transactional
    public LessonProgressResponse getLessonProgress(long enrollmentId, long lessonId, UserDetails userDetails) {

        Enrollment enrollment=enrollmentRepo.findById(enrollmentId).orElseThrow(
                ()-> new ApiException(
                        "Enrollment not found",
                        HttpStatus.NOT_FOUND,
                        "Enrollment not found"
                )
        );

        User student= userREpo.findByEmail(userDetails.getUsername()).orElseThrow(
                ()-> new ApiException(
                        "Student not found",
                        HttpStatus.NOT_FOUND,
                        "Student not found"
                )
        );

        if (!enrollment.getStudent().getId().equals(student.getId())) {
            throw new ApiException(
                    "Current user not enrolled",
                    HttpStatus.FORBIDDEN,
                    "Current user not enrolled"
            );
        }
        if(enrollment.getEnrollmentStatus()!= EnrollmentStatus.ACTIVE){
            throw new ApiException(
                    "Enrollment not active",
                    HttpStatus.BAD_REQUEST,
                    "Enrollment not active"
            );
        }
        if(enrollment.getCohort().getStatus()!= COHORTS_STATUS.IN_PROGRESS){
            throw new ApiException(
                    "Cohort not in_Progress",
                    HttpStatus.BAD_REQUEST,
                    "Cohort not in_Progress"
            );
        }

        Lessons lesson= lessonRepo.findById(lessonId).orElseThrow(
                ()-> new ApiException(
                        "Lesson not found",
                        HttpStatus.NOT_FOUND,
                        "Lesson not found"
                )
        );

        if(!lesson.getCourse().getId().equals(enrollment.getCohort().getCourse().getId())){
            throw new ApiException(
                    "Lesson does not belong to this course",
                    HttpStatus.BAD_REQUEST,
                    "Invalid lesson"
            );
        }

     LessonProgress lessonProgress= lessonProgressRepo.findByEnrollment_IdAndLesson_Id(enrollmentId,lessonId)
             .orElseGet(
                     ()->{
                         LessonProgress newLessonProgress=new LessonProgress();
                         newLessonProgress.setEnrollment(enrollment);
                         newLessonProgress.setLesson(lesson);

                         return lessonProgressRepo.save(newLessonProgress);
                     }
             );
        long totalLessons=enrollment.getCohort().getCourse().getLessons().size();
        long completedLessons=lessonProgressRepo.countByEnrollment_Id(enrollment.getId());
        BigDecimal progress = totalLessons == 0
                ? BigDecimal.ZERO
                : BigDecimal.valueOf(completedLessons)
                .multiply(BigDecimal.valueOf(100))
                .divide(
                        BigDecimal.valueOf(totalLessons),
                        2,
                        RoundingMode.HALF_UP);

    return       new LessonProgressResponse(
        lessonProgress.getId(),
        enrollmentId,
        lessonId,
        lessonProgress.getCompletedAt(),
        progress.toString()+"%"

);






    }
}
