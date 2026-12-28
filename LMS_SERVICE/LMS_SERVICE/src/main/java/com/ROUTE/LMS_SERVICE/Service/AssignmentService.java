package com.ROUTE.LMS_SERVICE.Service;

import com.ROUTE.LMS_SERVICE.DTOs.CreateAssignmentRequest;
import com.ROUTE.LMS_SERVICE.DTOs.CreateAssignmentResponse;
import com.ROUTE.LMS_SERVICE.Entity.Assignment;
import com.ROUTE.LMS_SERVICE.Entity.Cohort;
import com.ROUTE.LMS_SERVICE.Entity.User;
import com.ROUTE.LMS_SERVICE.Enums.LatePolicy;
import com.ROUTE.LMS_SERVICE.Exceptions.ApiException;
import com.ROUTE.LMS_SERVICE.Repository.AssignmentRepo;
import com.ROUTE.LMS_SERVICE.Repository.CohortRepo;
import com.ROUTE.LMS_SERVICE.Repository.UserREpo;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.hibernate.validator.internal.util.actions.NewInstance;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
@AllArgsConstructor
@Slf4j
public class AssignmentService {
    private final CohortRepo cohortRepo;
    private final UserREpo userRepo;
    private final AssignmentRepo assignmentRepo;

    @Transactional
    public CreateAssignmentResponse createAssignment(
            long cohortId,
            CreateAssignmentRequest request,
            UserDetails userDetails) {

        User instructor = userRepo.findByEmail(userDetails.getUsername())
                .orElseThrow(() -> new ApiException(
                        "Instructor not found",
                        HttpStatus.NOT_FOUND,
                        "Instructor not found"
                ));


        log.info("Username: {}", instructor.getFullName());
        log.info("Authorities: {}", userDetails.getAuthorities());

        Cohort cohort = cohortRepo.findById(cohortId)
                .orElseThrow(() -> new ApiException(
                        "Cohort not found",
                        HttpStatus.NOT_FOUND,
                        "Cohort not found"
                ));


        if (!cohort.getCourse().getInstructor().getId()
                .equals(instructor.getId())) {

            throw new ApiException(
                    "You are not the owner of this course",
                    HttpStatus.FORBIDDEN,
                    "You are not the owner of this course"
            );
        }

        if (request.latePolicy() == LatePolicy.FIXED_PENALTY) {

            if (request.penaltyPercent() == null ||
                    request.penaltyPercent().compareTo(BigDecimal.ZERO) < 0 ||
                    request.penaltyPercent().compareTo(new BigDecimal("100")) > 0) {

                throw new ApiException(
                        "Penalty must be between 0 and 100",
                        HttpStatus.BAD_REQUEST,
                        "Invalid penalty percentage"
                );
            }
        }

        Assignment assignment = new Assignment();

        assignment.setCohort(cohort);
        assignment.setTitle(request.title());
        assignment.setDescription(request.description());
        assignment.setMaxScore(request.maxScore().intValueExact());
        assignment.setLatePolicy(request.latePolicy());
        assignment.setDueAt(request.dueAt());

        if (request.latePolicy() == LatePolicy.FIXED_PENALTY) {
            assignment.setPenalty(request.penaltyPercent().intValueExact());
        }

        Assignment savedAssignment = assignmentRepo.save(assignment);

        return new CreateAssignmentResponse(
                savedAssignment.getId(),
                savedAssignment.getTitle(),
                savedAssignment.getDescription(),
                request.maxScore(),
                savedAssignment.getDueAt(),
                savedAssignment.getLatePolicy(),
                request.penaltyPercent(),
                savedAssignment.getCohort().getId()
        );
    }
}
