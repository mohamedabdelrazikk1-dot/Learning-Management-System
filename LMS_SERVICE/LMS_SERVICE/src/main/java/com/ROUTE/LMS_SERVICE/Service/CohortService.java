package com.ROUTE.LMS_SERVICE.Service;

import com.ROUTE.LMS_SERVICE.DTOs.*;
import com.ROUTE.LMS_SERVICE.Entity.*;
import com.ROUTE.LMS_SERVICE.Enums.COHORTS_STATUS;
import com.ROUTE.LMS_SERVICE.Enums.CourseStatus;
import com.ROUTE.LMS_SERVICE.Enums.EnrollmentStatus;
import com.ROUTE.LMS_SERVICE.Enums.UserRole;
import com.ROUTE.LMS_SERVICE.Exceptions.ApiException;
import com.ROUTE.LMS_SERVICE.Repository.*;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;

import org.hibernate.validator.internal.util.actions.NewInstance;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.*;


@Service
@AllArgsConstructor
public class CohortService {
    private final CohortRepo cohortRepo;
    private final CourseRepo courseRepo;
    private final EnrollmentRepo enrollmentRepo;
    private final SubmissionRepo  submissionRepo;
    private final AssignmentRepo assignmentRepo;
    private final GradeService gradeService;
    private final CertificateRepo certificateRepo;
    private final ApplicationEventPublisher eventPublisher;
    private final UserREpo userRepo;
    private final ReportRepo reportRepo;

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

     @Transactional
    public  ClosedCohortResponse closeCohort(long cohortId){
       Cohort cohort= cohortRepo.findById(cohortId).orElseThrow(
               () -> new ApiException(
                       "Cohort Not found",
                       HttpStatus.NOT_FOUND,
                       "Cohort Not Found"
               )
       );
       if (cohort.getStatus()!= COHORTS_STATUS.IN_PROGRESS) {
           throw new ApiException(
                   "Cohort Must be InProgress",
                   HttpStatus.CONFLICT,
                   "COHORT_MustBeInProgress"
           );
       }

        List<Enrollment> activeEnrollments =
                enrollmentRepo.findByCohort_IdAndEnrollmentStatus(cohortId,EnrollmentStatus.ACTIVE);


        List<Assignment> assignments= assignmentRepo.findByCohort_Id(cohortId);

       for (Enrollment enrollment : activeEnrollments) {

           List<BigDecimal> studentScores =new ArrayList<>();
           List<BigDecimal> assignmentsScores =new ArrayList<>();

           List<Submission> submissions= submissionRepo.findByAssignmentCohort_IdAndStudent_Id(
                   cohortId,
                   enrollment.getStudent().getId()

           );



           for (Assignment assignment : assignments) {
               assignmentsScores.add(
                       new BigDecimal(assignment.getMaxScore())
               );


               Submission submission= submissions.stream()
                       .filter(s->s.getAssignment().getId()==assignment.getId())
                       .findFirst().orElse(null);

               studentScores.add(
                       submission==null|| submission.getFinalSCore()==null?
                               new BigDecimal(0):submission.getFinalSCore()
               );

           }

           BigDecimal finalGrade= gradeService.calculateGrade(studentScores,assignmentsScores);
           enrollment.setFinalGrade(finalGrade);
           if(finalGrade.compareTo(BigDecimal.valueOf(60))>=0){
               enrollment.setEnrollmentStatus(EnrollmentStatus.PASSED);

               Certificate certificate=  Certificate.builder()
                       .verificationCode(generateVerificationCode())
                       .enrollment(enrollment)
                       .issuedAt(LocalDateTime.now())
                       .finalGrade(finalGrade)
                       .build();

               Certificate savedCertificate = certificateRepo.save(certificate);

               eventPublisher.publishEvent(
                       new CertificateIssued(
                               savedCertificate.getId(),
                               savedCertificate.getVerificationCode(),
                               savedCertificate.getEnrollment().getStudent().getId()
                       )
               );

           }else {
               enrollment.setEnrollmentStatus(EnrollmentStatus.FAILED);
           }


       }




    cohort.setStatus(COHORTS_STATUS.COMPLETED);
       return  new ClosedCohortResponse(
               cohortId,
               cohort.getStatus().toString()
       );








    }

    public String generateVerificationCode() {
        String code = UUID.randomUUID()
                .toString()
                .substring(0, 8)
                .toUpperCase();

        while (certificateRepo.existsByVerificationCode(code)) {
            code = UUID.randomUUID()
                    .toString()
                    .substring(0, 8)
                    .toUpperCase();
        }

        return code;
    }



    public List<LeaderboardDTO> leaderBord(long cohortId,UserDetails userDetails) {

        boolean accepted = false;

        Cohort cohort = cohortRepo.findById(cohortId).orElseThrow(
                () -> new ApiException(
                        "Cohort not found",
                        HttpStatus.NOT_FOUND,
                        "Cohort Not Found"
                )
        );

        if (cohort.getStatus()!= COHORTS_STATUS.COMPLETED) {
            throw new ApiException(
                    "Cohort must be Completed",
                    HttpStatus.CONFLICT,
                    "COHORT Must Be Completed"
            );

        }
        User user = userRepo.findByEmail(userDetails.getUsername()).orElseThrow(
                () -> new ApiException(
                        "User not found",
                        HttpStatus.NOT_FOUND
                        , "User not found"
                )
        );



        if (user.getRole() == UserRole.STUDENT) {
            if (cohort.getEnrollments().stream()
                    .anyMatch(enrollment ->
                            Objects.equals(
                                    user.getId(),
                                    enrollment.getStudent().getId()
                            ))) {
                accepted = true;
            }
        }

        if (user.getRole() == UserRole.INSTRUCTOR) {

            if (user.getId().equals(cohort.getCourse().getInstructor().getId())) {
                accepted = true;
            }
        }


        List<LeaderboardDTO> sortedStudents = null;
        if (accepted) {
            List<Enrollment> enrollments = enrollmentRepo.findByCohort_Id(cohortId);

            List<Enrollment> top10 = enrollments.stream().sorted(Comparator.comparing(Enrollment::getFinalGrade).reversed().thenComparing(
                    enrollment -> {
                        return enrollment.getStudent().getFullName();
                    }
            )).limit(10).toList();
            sortedStudents = new ArrayList<>();
            for (Enrollment enrollment : top10) {
                LeaderboardDTO leaderboardDTO = new LeaderboardDTO(
                        enrollment.getStudent().getFullName(),
                        enrollment.getFinalGrade()
                );
                sortedStudents.add(leaderboardDTO);

            }


        }


        return sortedStudents;


    }
    public List<CohortReportResponseDTO> getCohortReports(long minEnrollments) {

        return reportRepo.findReports(minEnrollments)
                .stream()
                .map(report -> new CohortReportResponseDTO(
                        report.getCohortId(),
                        report.getCourseTitle(),
                        report.getCohortName(),
                        report.getEnrolledCount(),
                        report.getPassedCount(),
                        report.getAverageFinalGrade()
                ))
                .toList();
    }



  }



