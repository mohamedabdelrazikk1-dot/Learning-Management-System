package com.ROUTE.LMS_SERVICE.Service;

import com.ROUTE.LMS_SERVICE.DTOs.EnrollmentResponse;
import com.ROUTE.LMS_SERVICE.DTOs.MyEnrollmentsResponse;
import com.ROUTE.LMS_SERVICE.Entity.Cohort;
import com.ROUTE.LMS_SERVICE.Entity.Course;
import com.ROUTE.LMS_SERVICE.Entity.Enrollment;
import com.ROUTE.LMS_SERVICE.Entity.User;
import com.ROUTE.LMS_SERVICE.Enums.COHORTS_STATUS;
import com.ROUTE.LMS_SERVICE.Enums.EnrollmentStatus;
import com.ROUTE.LMS_SERVICE.Exceptions.ApiException;
import com.ROUTE.LMS_SERVICE.Repository.CohortRepo;
import com.ROUTE.LMS_SERVICE.Repository.EnrollmentRepo;
import com.ROUTE.LMS_SERVICE.Repository.LessonProgressRepo;
import com.ROUTE.LMS_SERVICE.Repository.UserREpo;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@AllArgsConstructor
public class EnrollmentService {

    private final CohortRepo cohortRepo;
    private final EnrollmentRepo enrollmentRepo;
    private final UserREpo userRepo;
    private final ApplicationEventPublisher applicationEventPublisher;
    private final LessonProgressRepo lessonProgressRepo;
    @Transactional
    public EnrollmentResponse enroll (long cohortID, UserDetails userDetails){

        Cohort cohort= cohortRepo.findById(cohortID).orElseThrow(
                ()->new ApiException(
                        "cohort Not Found",
                        HttpStatus.NOT_FOUND,
                        "cohort Not Found"
                )
        );
        if(cohort.getStatus()!= COHORTS_STATUS.OPEN) {
            throw new ApiException(
                    "COHORT_NOT_OPEN",
                    HttpStatus.CONFLICT,
                    "COHORT_NOT_OPEN"
            );
        }
        String studentEmail=userDetails.getUsername();
        User student = userRepo.findByEmail(studentEmail).orElseThrow(
                ()->new ApiException(
                        "User Not Found",
                        HttpStatus.NOT_FOUND,
                        "User Not Found"
                )
        );

        boolean isEnrollment= enrollmentRepo.existsByStudent_IdAndCohort_Id(student.getId(),cohortID);
        if(isEnrollment){
            throw new ApiException(
                    "ALREADY_ENROLLED",
                    HttpStatus.CONFLICT,
                    "ALREADY_ENROLLED"
            );

        }
        Course prerequisite= cohort.getCourse().getPrerequisite();
        if(prerequisite!=null&&!enrollmentRepo.existsByStudent_IdAndCohort_Course_IdAndEnrollmentStatus(student.getId(), prerequisite.getId(), EnrollmentStatus.PASSED)){
            throw new ApiException(
                    "prerequisite Not Met",
                    HttpStatus.UNPROCESSABLE_CONTENT,
                    "prerequisite Not Met"
            );


        }
        long activeEnrollments =
                enrollmentRepo.countByCohort_IdAndEnrollmentStatus(cohort.getId(), EnrollmentStatus.ACTIVE);

        if(activeEnrollments>=cohort.getCapacity()){
            throw new ApiException(
                    "Cohort is full",
                    HttpStatus.CONFLICT,
                    "COHORT_FULL"
            );
        }

        Enrollment enrollment =new Enrollment();

        enrollment.setEnrollmentStatus(EnrollmentStatus.ACTIVE);
        enrollment.setCohort(cohort);
        enrollment.setEnrolledAt(LocalDateTime.now());
        enrollment.setStudent(student);
        enrollmentRepo.save(enrollment);

        applicationEventPublisher.publishEvent(
                new EnrollmentResponse(
                        "Your Enrollment did successfully",
                        cohortID,
                        cohort.getStartDate(),
                        cohort.getEndDate(),
                        enrollment.getEnrollmentStatus(),
                        student.getId(),
                        student.getFullName()
                )
        );

        return new EnrollmentResponse(
                "Your Enrollment did successfully",
                cohortID,
                cohort.getStartDate(),
                cohort.getEndDate(),
                enrollment.getEnrollmentStatus(),
                student.getId(),
                student.getFullName()


        );

















    }

    public void withDrawEnrollment(long enrollmentID,UserDetails userDetails){


       Enrollment enrollment= enrollmentRepo.findById(enrollmentID).orElseThrow(
               ()->new ApiException(
                        "Enrollment not found",
                       HttpStatus.NOT_FOUND,
                       "Enrollment not found"
               )
       );

        String studentEmail=userDetails.getUsername();
        User student = userRepo.findByEmail(studentEmail).orElseThrow(
                ()->new ApiException(
                        "User Not Found",
                        HttpStatus.NOT_FOUND,
                        "User Not Found"
                )
        );
        if (!enrollment.getStudent().getId().equals(student.getId())) {
            throw new ApiException(
                    "You cannot withdraw another student's enrollment",
                    HttpStatus.FORBIDDEN,
                    "Forbidden"
            );
        }

  if (enrollment.getCohort().getStatus()==COHORTS_STATUS.COMPLETED){
        throw new ApiException(
                "Can not withdraw",
                HttpStatus.CONFLICT,
                "Can not withdraw"
        );


  }
  enrollment.setEnrollmentStatus(EnrollmentStatus.WITHDRAWN);
  enrollmentRepo.save(enrollment);

    }
    @Transactional
    public List<MyEnrollmentsResponse> myEnrollments(UserDetails userDetails){

        String studentEmail=userDetails.getUsername();
        User student = userRepo.findByEmail(studentEmail).orElseThrow(
                ()->new ApiException(
                        "User Not Found",
                        HttpStatus.NOT_FOUND,
                        "User Not Found"
                )
        );


        List<Enrollment> enrollments = enrollmentRepo.findByStudent_Id(student.getId()).orElseThrow(
                ()->new ApiException(
                        "Not Found",
                        HttpStatus.NOT_FOUND,
                        "Not Found"
                )
        );


        List<MyEnrollmentsResponse> myEnrollmentsResponse = new ArrayList<>();
        for (Enrollment enrollment : enrollments) {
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

            myEnrollmentsResponse.add(new MyEnrollmentsResponse(
                    enrollment.getCohort().getCourse().getTitle(),
                    enrollment.getCohort().getName(),
                    enrollment.getEnrollmentStatus(),
                    progress

            ));
        }
        return myEnrollmentsResponse;



    }




}
