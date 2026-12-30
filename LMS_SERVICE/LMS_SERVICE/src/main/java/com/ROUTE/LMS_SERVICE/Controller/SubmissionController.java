package com.ROUTE.LMS_SERVICE.Controller;

import com.ROUTE.LMS_SERVICE.DTOs.*;
import com.ROUTE.LMS_SERVICE.DesignPattern.LateSubmissionPolicy;
import com.ROUTE.LMS_SERVICE.Service.SubmissionService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@AllArgsConstructor

public class SubmissionController {
    private final SubmissionService submissionService;
@PostMapping("/api/v1/assignments/{id}/submissions ")
@PreAuthorize("hasRole('STUDENT')")
    public SubmitAssignmentResponse submitAssignment(

            @PathVariable long id ,
            @RequestBody SubmitAssignmentRequest submitAssignmentRequest
            ,@AuthenticationPrincipal UserDetails userDetails
    ){


    return submissionService.submitAssignment(id,userDetails,submitAssignmentRequest);
}
    @PutMapping("/api/v1/submissions/{id}/grade")
    @PreAuthorize("hasRole('INSTRUCTOR')")
    public ResponseEntity<GradeSubmissionResponse> gradeSubmission(
            @PathVariable Long id,
            @Valid @RequestBody GradeSubmissionRequest request,
            @AuthenticationPrincipal UserDetails userDetails
    ) {
        return ResponseEntity.ok(
                submissionService.gradeSubmission(id, request, userDetails)
        );
    }
    @GetMapping("/api/v1/submissions/{id}")
    @PreAuthorize("hasAnyRole('INSTRUCTOR','ADMIN','STUDENT')")
    public ResponseEntity<ViewSubmissionResponse> viewSubmission(
            @PathVariable long id, @AuthenticationPrincipal UserDetails userDetails
    )

    {
   return ResponseEntity.ok(submissionService.viewSubmission(id,userDetails));

    }

}
