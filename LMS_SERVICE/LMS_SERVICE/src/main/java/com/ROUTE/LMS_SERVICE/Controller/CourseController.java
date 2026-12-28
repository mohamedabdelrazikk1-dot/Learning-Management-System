package com.ROUTE.LMS_SERVICE.Controller;

import com.ROUTE.LMS_SERVICE.DTOs.*;
import com.ROUTE.LMS_SERVICE.Service.CourseService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/courses")
@AllArgsConstructor
public class CourseController {
    private final CourseService courseService;

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN','INSTRUCTOR')")
    public CreateCourseResponse createCourse(@RequestBody @Valid CreateCourseRequest request,
                                             @AuthenticationPrincipal UserDetails userDetails) {
        return courseService.createCourse(request,userDetails);
    }
    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','INSTRUCTOR')")
    public UpdateCourseResponse updateCourse(@RequestBody @Valid UpdateCourseRequest request, @PathVariable Long id
    ,@AuthenticationPrincipal UserDetails userDetails
    ){

        return courseService.updateCourse(id,request,userDetails);

    }

    @PostMapping("/{id}/lessons")
    @PreAuthorize("hasAnyRole('ADMIN','INSTRUCTOR')")
    public AddLessonResponse addLesson(@RequestBody @Valid AddLessonRequest request,
                                       @PathVariable Long id,
                                       @AuthenticationPrincipal UserDetails userDetails
    ){

        return courseService.addLesson(request,id,userDetails);

    }

    @PatchMapping("/{id}/publish")
    @PreAuthorize("hasAnyRole('ADMIN','INSTRUCTOR')")
    public PublishCourseResponse publishCourse(@PathVariable  long id,@AuthenticationPrincipal UserDetails userDetails)
    {
        return courseService.publishCourse(id,userDetails);
    }


    @PatchMapping("/{id}/archive")
    @PreAuthorize("hasAnyRole('ADMIN,'INSTRUCTOR')")
    public ArchiveCourseResponse archiveCourse(@PathVariable  long id,@AuthenticationPrincipal UserDetails userDetails){
        return courseService.archiveCourse(id, userDetails);
    }


}
