package com.ROUTE.LMS_SERVICE.Controller;

import com.ROUTE.LMS_SERVICE.DTOs.*;
import com.ROUTE.LMS_SERVICE.Service.CourseService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/courses")
@AllArgsConstructor
public class CourseController {
    private final CourseService courseService;

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    public CreateCourseResponse createCourse(@RequestBody @Valid CreateCourseRequest request){
        return courseService.createCourse(request);
    }
    @PutMapping("/{id}")
    public UpdateCourseResponse updateCourse(@RequestBody @Valid UpdateCourseRequest request, @PathVariable Long id){

        return courseService.updateCourse(id,request);

    }

    @PostMapping("/{id}/lessons")
    public AddLessonResponse addLesson(@RequestBody @Valid AddLessonRequest request, @PathVariable Long id){

        return courseService.addLesson(request,id);

    }

    @PatchMapping("/{id}/publish")
    public PublishCourseResponse publishCourse(@PathVariable  long id){
        return courseService.publishCourse(id);
    }


    @PatchMapping("/{id}/archive")
    public ArchiveCourseResponse archiveCourse(@PathVariable  long id){
        return courseService.archiveCourse(id);
    }


}
