package com.ROUTE.LMS_SERVICE.Controller;

import com.ROUTE.LMS_SERVICE.DTOs.CreateAssignmentRequest;
import com.ROUTE.LMS_SERVICE.DTOs.CreateAssignmentResponse;
import com.ROUTE.LMS_SERVICE.Service.AssignmentService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@AllArgsConstructor

public class AssignmentController {

    private final AssignmentService assignmentService;
    @PostMapping("/api/v1/cohorts/{id}/assignments")
    @PreAuthorize("hasRole('INSTRUCTOR')")
    public ResponseEntity<CreateAssignmentResponse> createAssignment(

            @PathVariable long id , @RequestBody CreateAssignmentRequest request , @AuthenticationPrincipal UserDetails user
            ){

        return ResponseEntity.ok(assignmentService.createAssignment(id,request,user));
    }
}
