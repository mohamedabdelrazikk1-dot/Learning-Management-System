package com.ROUTE.LMS_SERVICE.Service;

import com.ROUTE.LMS_SERVICE.DTOs.*;
import com.ROUTE.LMS_SERVICE.DesignPattern.LateSubmissionPolicy;
import com.ROUTE.LMS_SERVICE.DesignPattern.LateSubmissionPolicyFactory;
import com.ROUTE.LMS_SERVICE.Entity.Assignment;
import com.ROUTE.LMS_SERVICE.Entity.Submission;
import com.ROUTE.LMS_SERVICE.Entity.User;
import com.ROUTE.LMS_SERVICE.Enums.EnrollmentStatus;
import com.ROUTE.LMS_SERVICE.Enums.LatePolicy;
import com.ROUTE.LMS_SERVICE.Enums.SubmissionStatus;
import com.ROUTE.LMS_SERVICE.Enums.UserRole;
import com.ROUTE.LMS_SERVICE.Exceptions.ApiException;
import com.ROUTE.LMS_SERVICE.Repository.AssignmentRepo;
import com.ROUTE.LMS_SERVICE.Repository.EnrollmentRepo;
import com.ROUTE.LMS_SERVICE.Repository.SubmissionRepo;
import com.ROUTE.LMS_SERVICE.Repository.UserREpo;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Service
@AllArgsConstructor
public class SubmissionService {
    private final AssignmentRepo assignmentRepo;
    private final UserREpo userRepo;
    private final EnrollmentRepo enrollmentRepo;
    private final SubmissionRepo submissionRepo;
    private final LateSubmissionPolicyFactory lateSubmissionPolicyFactory;
@Transactional
    public SubmitAssignmentResponse submitAssignment(long assignmentId, UserDetails userDetails, SubmitAssignmentRequest request){

         Assignment assignment= assignmentRepo.findById(assignmentId).orElseThrow(
                 () -> new ApiException(
                         "Assignment Not found",
                         HttpStatus.NOT_FOUND,
                         "Assignment Not Found"
                 )
         );

        User student = userRepo.findByEmail(userDetails.getUsername())
                .orElseThrow( () -> new ApiException(
                        "Student not found",
                        HttpStatus.NOT_FOUND,
                        "Student Not Found"
                ));
        Long cohortId = assignment.getCohort().getId();

        boolean activeEnrollment = enrollmentRepo
                .existsByStudent_IdAndCohort_IdAndEnrollmentStatus(
                        student.getId(),
                        cohortId,
                        EnrollmentStatus.ACTIVE
                );
        if (!activeEnrollment) {
            throw new ApiException(
                    "Active enrollment required",
                    HttpStatus.FORBIDDEN,
                    "Student must have an active enrollment in this cohort"
            );
        }
        if (submissionRepo.existsByAssignment_IdAndStudent_Id(
                assignmentId, student.getId())) {

            throw new ApiException(
                    "Submission already exists",
                    HttpStatus.CONFLICT,
                    "One submission per student per assignment"
            );}

        LocalDateTime submittedAt = LocalDateTime.now();
        LateSubmissionPolicy policy= lateSubmissionPolicyFactory.getLatePolicy(assignment.getLatePolicy());
        boolean late= policy.handle(assignment,submittedAt);
        Submission submission = new Submission();
        submission.setAssignment(assignment);
        submission.setStudent(student);
        submission.setContent(request.content());
        submission.setSubmittedAt(submittedAt);
        submission.setLate(late);
        submission.setStatus(SubmissionStatus.SUBMITTED);

        Submission saved = submissionRepo.save(submission);

        return new SubmitAssignmentResponse(
                saved.getAssignment().getId(),
                saved.getStudent().getId(),
                saved.getContent(),
                saved.getSubmittedAt(),
                saved.getLate(),
                saved.getStatus()
        );

    }


    @Transactional
    public GradeSubmissionResponse gradeSubmission(
            Long submissionId,
            GradeSubmissionRequest request,
            UserDetails userDetails
    ) {

        User instructor = userRepo.findByEmail(userDetails.getUsername())
                .orElseThrow(() -> new ApiException(
                        "Instructor not found",
                        HttpStatus.NOT_FOUND,
                        "Instructor not found"
                ));

        Submission submission = submissionRepo.findById(submissionId)
                .orElseThrow(() -> new ApiException(
                        "Submission not found",
                        HttpStatus.NOT_FOUND,
                        "Submission not found"
                ));

        Assignment assignment = submission.getAssignment();

        if (!assignment.getCohort().getCourse()
                .getInstructor().getId().equals(instructor.getId())) {

            throw new ApiException(
                    "You are not the instructor of this course",
                    HttpStatus.FORBIDDEN,
                    "Access denied"
            );
        }


        BigDecimal score = request.score();

        BigDecimal maxScore = BigDecimal.valueOf(assignment.getMaxScore());

        if (score.compareTo(maxScore) > 0) {
            throw new ApiException(
                    "Score exceeds maximum score",
                    HttpStatus.BAD_REQUEST,
                    "Score must be between 0 and " + maxScore
            );
        }

        BigDecimal finalScore = score;


        if (Boolean.TRUE.equals(submission.getLate())
                && assignment.getLatePolicy() == LatePolicy.FIXED_PENALTY) {

            BigDecimal penalty = BigDecimal.valueOf(assignment.getPenalty());

            BigDecimal multiplier = BigDecimal.ONE.subtract(
                    penalty.divide(BigDecimal.valueOf(100), 4, RoundingMode.HALF_UP)
            );

            finalScore = score.multiply(multiplier)
                    .setScale(2, RoundingMode.HALF_UP);
        }

        submission.setScore(score);
        submission.setFinalSCore(finalScore);
        submission.setFeedback(request.feedback());

        Submission savedSubmission = submissionRepo.save(submission);

        return new GradeSubmissionResponse(
                savedSubmission.getId(),
                savedSubmission.getScore(),
                savedSubmission.getFinalSCore(),
                savedSubmission.getFeedback()
        );
    }
@Transactional
    public ViewSubmissionResponse viewSubmission(Long submissionId,UserDetails userDetails) {

    Submission submission=submissionRepo.findById(submissionId).orElseThrow(() -> new ApiException(
            "Submission Not Found",
            HttpStatus.NOT_FOUND,
            "Submission Not Found"
    ));

     User user= userRepo.findByEmail(userDetails.getUsername()).orElseThrow(() -> new ApiException(
             "User not found",
                HttpStatus.NOT_FOUND,
                "User not found"
     ));

     if(user.getRole()== UserRole.STUDENT){
         if(!submission.getStudent().getId().equals(user.getId())){
             throw new ApiException(
                     "Submission Not Found",
                     HttpStatus.NOT_FOUND,
                     "Submission Not Found"
             );

         }
     }

     if(user.getRole()== UserRole.INSTRUCTOR){
         if(!submission.getAssignment().getCohort().getCourse().getInstructor().getId().equals(user.getId())){
             throw new ApiException(
                     "Submission Not Found",
                     HttpStatus.NOT_FOUND,
                     "Submission Not Found"
             );

         }
     }

     return new ViewSubmissionResponse(
             submission.getStudent().getId(),
             submission.getStudent().getFullName(),
             submission.getContent(),
             submission.getAssignment().getTitle(),
             submission.getSubmittedAt(),
             submission.getFeedback(),
             submission.getStatus(),
             submission.getFinalSCore()
     );

    }
}
