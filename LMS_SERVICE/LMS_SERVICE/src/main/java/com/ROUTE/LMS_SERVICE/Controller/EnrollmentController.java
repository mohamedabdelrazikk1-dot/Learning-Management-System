package com.ROUTE.LMS_SERVICE.Controller;

import com.ROUTE.LMS_SERVICE.DTOs.EnrollmentResponse;
import com.ROUTE.LMS_SERVICE.DTOs.MyEnrollmentsResponse;
import com.ROUTE.LMS_SERVICE.Service.EnrollmentService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/cohorts")
@AllArgsConstructor
public class EnrollmentController {
    private final EnrollmentService enrollmentService;

    @PreAuthorize("hasRole('STUDENT')")
    @PostMapping("/{id}/enrollments")
    public ResponseEntity<EnrollmentResponse> enroll(@PathVariable long id, @AuthenticationPrincipal UserDetails userDetails) {

        return ResponseEntity.status(HttpStatus.CREATED).
                body(enrollmentService.enroll(id, userDetails));
    }

    @PreAuthorize("hasRole('STUDENT')")
    @DeleteMapping("/enrollments/{id}")
    public void deleteEnrollment(@PathVariable long id,@AuthenticationPrincipal UserDetails userDetails) {
        enrollmentService.withDrawEnrollment(id, userDetails);
        ResponseEntity.status(HttpStatus.OK);
    }
    @PreAuthorize("hasRole('STUDENT')")
    @GetMapping("/enrollments/me")
    public ResponseEntity<List<MyEnrollmentsResponse>> myEnrollments( @AuthenticationPrincipal UserDetails userDetails) {
           return ResponseEntity.status(HttpStatus.OK).body(enrollmentService.myEnrollments(userDetails));
    }

}
