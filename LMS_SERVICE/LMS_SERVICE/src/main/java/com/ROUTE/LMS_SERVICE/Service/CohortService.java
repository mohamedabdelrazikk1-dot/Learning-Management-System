package com.ROUTE.LMS_SERVICE.Service;

import com.ROUTE.LMS_SERVICE.DTOs.*;
import com.ROUTE.LMS_SERVICE.Entity.Cohort;
import com.ROUTE.LMS_SERVICE.Entity.Course;
import com.ROUTE.LMS_SERVICE.Entity.Enrollment;
import com.ROUTE.LMS_SERVICE.Entity.User;
import com.ROUTE.LMS_SERVICE.Enums.COHORTS_STATUS;
import com.ROUTE.LMS_SERVICE.Enums.CourseStatus;
import com.ROUTE.LMS_SERVICE.Enums.EnrollmentStatus;
import com.ROUTE.LMS_SERVICE.Exceptions.ApiException;
import com.ROUTE.LMS_SERVICE.Repository.CohortRepo;
import com.ROUTE.LMS_SERVICE.Repository.CourseRepo;
import com.ROUTE.LMS_SERVICE.Repository.EnrollmentRepo;
import com.ROUTE.LMS_SERVICE.Repository.UserREpo;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;

import org.springframework.context.ApplicationEventPublisher;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;


@Service
@AllArgsConstructor
public class CohortService {
    private final CohortRepo cohortRepo;
    private final CourseRepo courseRepo;
    private final EnrollmentRepo enrollmentRepo;
    private final UserREpo userRepo;


   @Transactional
    public OpenCohortResponse openCohort(@Valid OpenCohortRequest request) {

        Course course =  courseRepo.findById(request.courseId()).orElseThrow(
                ()->new ApiException(
                        "Course Not Found",
                        HttpStatus.NOT_FOUND,
                        "Course Not Found"
                )

        );

        if(course.getStatus()!= CourseStatus.PUBLISHED){
            throw new ApiException(
                    "Course Must Be Published",
                    HttpStatus.BAD_REQUEST,
                    "Course Must Be Published"
            );
        }
        if (!request.startDate().isBefore(request.endData())) {
            throw new ApiException(
                    "Invalid dates",
                    HttpStatus.BAD_REQUEST,
                    "START_DATE_MUST_BE_BEFORE_END_DATE"
            );

        }

        Cohort cohort= new  Cohort();
        cohort.setCourse(course);
        cohort.setName(request.name());
        cohort.setCapacity(request.capacity());
        cohort.setStartDate(request.startDate());
        cohort.setEndDate(request.endData());
        cohort.setStatus(COHORTS_STATUS.OPEN);

      Cohort savedCohort=  cohortRepo.save(cohort);

       return
               new OpenCohortResponse(

              savedCohort.getName(),
              savedCohort.getStartDate(),
              savedCohort.getCourse().getId(),
              savedCohort.getEndDate()
      );




    }

    @Transactional

    public UpdateCohortStatusResponse UpdateCohortStatus (@Valid UpdateCohortStatusRequest request,long cohortId) {

       Cohort cohort= cohortRepo.findById(cohortId).orElseThrow(
               ()->new ApiException(
                       "Cohort Not Found",
                       HttpStatus.NOT_FOUND,
                       "Cohort Not Found"
               )
       );

      boolean allowed =
              (request.status()== COHORTS_STATUS.IN_PROGRESS && cohort.getStatus()== COHORTS_STATUS.OPEN)
              ||(request.status()== COHORTS_STATUS.CANCELLED && cohort.getStatus()== COHORTS_STATUS.OPEN)
              || (request.status()== COHORTS_STATUS.CANCELLED && cohort.getStatus()== COHORTS_STATUS.IN_PROGRESS);

     if(!allowed){
         throw new ApiException(
                 "Invalid status transition",
                 HttpStatus.CONFLICT,
                 "INVALID_STATUS_TRANSITION"
         );
     }
     cohort.setStatus(request.status());

       return new UpdateCohortStatusResponse(
               cohort.getStatus()
       );

    }




  }



