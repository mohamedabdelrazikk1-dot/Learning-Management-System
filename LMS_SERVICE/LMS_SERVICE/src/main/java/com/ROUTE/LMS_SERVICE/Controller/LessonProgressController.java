package com.ROUTE.LMS_SERVICE.Controller;

import com.ROUTE.LMS_SERVICE.DTOs.LessonProgressResponse;
import com.ROUTE.LMS_SERVICE.Service.LessonProgressService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@AllArgsConstructor
public class LessonProgressController {
    private final LessonProgressService lessonProgressService;
@PostMapping("/api/v1/enrollments/{id}/lessons/{lessonId}/complete")
@PreAuthorize("hasRole('STUDENT')")
    public ResponseEntity<LessonProgressResponse> completeLesson(@PathVariable Long id, @PathVariable Long lessonId, @AuthenticationPrincipal UserDetails userDetails){
     return ResponseEntity.ok().body(
             lessonProgressService.getLessonProgress(id, lessonId, userDetails)
     );
}
}
