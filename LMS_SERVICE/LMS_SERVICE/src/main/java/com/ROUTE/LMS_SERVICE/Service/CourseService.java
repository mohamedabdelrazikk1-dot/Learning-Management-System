package com.ROUTE.LMS_SERVICE.Service;

import com.ROUTE.LMS_SERVICE.DTOs.*;
import com.ROUTE.LMS_SERVICE.Entity.Course;
import com.ROUTE.LMS_SERVICE.Entity.Lessons;
import com.ROUTE.LMS_SERVICE.Entity.Tag;
import com.ROUTE.LMS_SERVICE.Entity.User;
import com.ROUTE.LMS_SERVICE.Enums.CourseStatus;
import com.ROUTE.LMS_SERVICE.Enums.UserRole;
import com.ROUTE.LMS_SERVICE.Exceptions.ApiException;
import com.ROUTE.LMS_SERVICE.Repository.CourseRepo;
import com.ROUTE.LMS_SERVICE.Repository.LessonRepo;
import com.ROUTE.LMS_SERVICE.Repository.UserREpo;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class CourseService {


    private final CourseRepo courseRepo;
    private final UserREpo userRepo;
    private final TagService tagService;
    private final LessonRepo lessonRepo;

    @Transactional
    public CreateCourseResponse createCourse(
            CreateCourseRequest request,
            UserDetails userDetails
    ) {
        String title = request.title().trim();

        if (courseRepo.existsByTitleIgnoreCase(title)) {
            throw new ApiException(
                    "Title already exists",
                    HttpStatus.CONFLICT,
                    "Title already exists"
            );
        }


        Course prerequisite = null;

        if (request.prerequisiteId() != null) {
            prerequisite = courseRepo.findById(request.prerequisiteId())
                    .orElseThrow(() ->  new ApiException(
                    "User does not exist",
                    HttpStatus.NOT_FOUND,
                    "User does not exist"
            ));
        }

        String email=userDetails.getUsername();

        User instructor = userRepo.findByEmail(email).orElseThrow(
                ()-> new ApiException(
                        "User does not exist",
                        HttpStatus.NOT_FOUND,
                        "User does not exist"
                )

        );

        Set<Tag> tags = tagService.addTags(request.tagsSet());

        Course course = new Course();
        course.setTitle(title);
        course.setDescription(request.desc().trim());
        course.setLevel(request.level());
        course.setStatus(CourseStatus.DRAFT);
        course.setInstructor(instructor);
        course.setPrerequisite(prerequisite);
        course.setTags(tags);
        log.info("Saving course with title: " + title);
        Course savedCourse = courseRepo.save(course);

        Set<String> tagNames = savedCourse.getTags()
                .stream()
                .map(Tag::getName)
                .collect(Collectors.toSet());

        return CreateCourseResponse.builder()
                .id(savedCourse.getId())
                .title(savedCourse.getTitle())
                .desc(savedCourse.getDescription())
                .level(savedCourse.getLevel())
                .status(savedCourse.getStatus())
                .tags(tagNames)
                .createdAt(savedCourse.getCreatedAt())
                .updatedAt(savedCourse.getUpdatedAt())
                .build();
    }
  @Transactional
    public UpdateCourseResponse updateCourse(Long courseId, UpdateCourseRequest request,UserDetails userDetails) {

        Course course= courseRepo.findById(courseId).orElseThrow(
                () -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Course not found")
        );
        if(course.getStatus().equals(CourseStatus.ARCHIVED)) {
            throw new ResponseStatusException
                    (HttpStatus.CONFLICT,
                            "Archived course cannot update ");
        }

        String title = request.title().trim();
        if (courseRepo.existsByTitleIgnoreCaseAndIdNot(title, courseId)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Title already exists: " + title);
        }
      Course prerequisite = null;

      if (request.prerequisiteId() != null) {
          if (request.prerequisiteId().equals(courseId)) {
              throw new ResponseStatusException(
                      HttpStatus.BAD_REQUEST,
                      "A course cannot be its own prerequisite"
              );
          }

          prerequisite = courseRepo.findById(request.prerequisiteId())
                  .orElseThrow(() -> new ResponseStatusException(
                          HttpStatus.NOT_FOUND, "Prerequisite course not found"
                  ));
      }

      User user = userRepo.findByEmail(userDetails.getUsername()).orElseThrow(
              ()-> new ApiException(
                      "User not found",
                      HttpStatus.NOT_FOUND,
                      "User not found"
              )
      );

      boolean isOwner=course.getInstructor().getId().equals(user.getId());
      boolean isAdmin=user.getRole().equals(UserRole.ADMIN);

      if(!isOwner&&!isAdmin) {
          throw new ApiException(
                  "You are not own that course",
                  HttpStatus.FORBIDDEN,
                  "You are not own that course"
          );
      }

      log.info("Updating course with title: " + title);

        course.setTitle(request.title().trim());
        course.setDescription(request.description().trim());
        course.setLevel(request.level());
        course.setStatus(request.courseStatus());
        course.setPrerequisite(prerequisite);
        course.setTags(tagService.addTags(request.tagNames()));
        course.setUpdatedAt(request.updatedAt());
        courseRepo.saveAndFlush(course);
Set<String> tags = course.getTags().stream().map(Tag::getName).collect(Collectors.toSet());

      return UpdateCourseResponse.builder()
              .id(courseId)
              .title(course.getTitle())
              .description(course.getDescription())
              .level(course.getLevel())
              .status(course.getStatus())
              .updatedAt(course.getUpdatedAt())
              .tags(tags)
              .createdAt(course.getCreatedAt())
              .build();


    }

    @Transactional
    public AddLessonResponse addLesson(AddLessonRequest request,Long courseId,UserDetails userDetails) {

        Course course = courseRepo.findById(courseId).orElseThrow(
                () -> new ApiException(
                        "Course Not found",
                        HttpStatus.NOT_FOUND,
                        "COURSE NOT FOUND"
                )
        );

        String email = userDetails.getUsername();
        User user = userRepo.findByEmail(email).orElseThrow(
                () -> new ApiException(
                        "User Not Found",
                        HttpStatus.NOT_FOUND,
                        "USER NOT FOUND"
                )
        );
        boolean isOwner=course.getInstructor().getId().equals(user.getId());
        boolean isAdmin=user.getRole().equals(UserRole.ADMIN);

        if(!isOwner&&!isAdmin) {
            throw new ApiException(
                    "You are not own that course",
                    HttpStatus.FORBIDDEN,
                    "You are not own that course"
            );
        }
        if(lessonRepo.existsByCourse_IdAndOrderIndex(courseId, request.orderIndex())) {
            throw new ApiException(
                    "The OrderIndex is Already exists",
                    HttpStatus.CONFLICT,
                    "DUPLICATE_ORDER_INDEX"
            );
        }




        Lessons lessons = new Lessons();
        lessons.setTitle(request.title().trim());
        lessons.setOrderIndex(request.orderIndex());
        lessons.setLesson_content(request.lessonContent());
        lessons.setDurationMinutes(request.durationMinute());
        lessons.setCourse(course);
    Lessons savedLesson=   lessonRepo.save(lessons);



        return new AddLessonResponse(
                savedLesson.getTitle(),
                savedLesson.getLesson_content(),
                savedLesson.getOrderIndex(),
                savedLesson.getDurationMinutes(),
                savedLesson.getCourse().getId()
        );





    }
    @Transactional
    public PublishCourseResponse publishCourse(  Long courseId,UserDetails userDetails) {
        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();
        Course course = courseRepo.findById(courseId).orElseThrow(
                () -> new ApiException(
                        "Course Not Found",
                        HttpStatus.NOT_FOUND,
                        "COURSE NOT FOUND"
                )
        );

        String email = userDetails.getUsername();
        User user= userRepo.findByEmail(email).orElseThrow(
                () -> new ApiException(
                        "User Not Found",
                        HttpStatus.NOT_FOUND,
                        "USER NOT FOUND"
                )
        );

        boolean isOwner=course.getInstructor().getId().equals(user.getId());
        boolean isAdmin=user.getRole().equals(UserRole.ADMIN);

        if(!isOwner&&!isAdmin) {
            throw new ApiException(
                    "You are not own that course",
                    HttpStatus.FORBIDDEN,
                    "You are not own that course"
            );
        }
         if(course.getStatus()!=CourseStatus.DRAFT){
             throw new ApiException(
                     "Only Draft Courses are allowed to publish",
                     HttpStatus.BAD_REQUEST,
                     "Only Draft Courses can be published"
             );
         }
         if (course.getLessons().size() <= 0){
             throw new ApiException(
                     "Only  Courses that have lessons are allowed to publish",
                     HttpStatus.BAD_REQUEST,
                     "Only  Courses that have lessons are allowed to publish"
             );
         }

         course.setStatus(CourseStatus.PUBLISHED);
         course.setUpdatedAt(LocalDateTime.now());

        Course savedCourse=    courseRepo.save(course);

            return new PublishCourseResponse(
                    savedCourse.getId(),
                    savedCourse.getTitle(),
                    savedCourse.getUpdatedAt(),
                    savedCourse.getStatus()
            );




    }
    @Transactional
    public ArchiveCourseResponse archiveCourse(  Long courseId,UserDetails userDetails) {
        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();
        Course course = courseRepo.findById(courseId).orElseThrow(
                () -> new ApiException(
                        "Course Not Found",
                        HttpStatus.NOT_FOUND,
                        "COURSE NOT FOUND"
                )
        );

        String email=userDetails.getUsername();
        User user= userRepo.findByEmail(email).orElseThrow(
                () -> new ApiException(
                        "User Not Found",
                        HttpStatus.NOT_FOUND,
                        "USER NOT FOUND"
                )
        );

        boolean isOwner=course.getInstructor().getId().equals(user.getId());
        boolean isAdmin=user.getRole().equals(UserRole.ADMIN);

        if(!isOwner&&!isAdmin) {
            throw new ApiException(
                    "You are not own that course",
                    HttpStatus.FORBIDDEN,
                    "You are not own that course"
            );
        }
        if(course.getStatus()!=CourseStatus.PUBLISHED){
            throw new ApiException(
                    "Only Published Courses are allowed to publish",
                    HttpStatus.BAD_REQUEST,
                    "Only Published Courses can be published"
            );
        }

        course.setStatus(CourseStatus.ARCHIVED);
        course.setUpdatedAt(LocalDateTime.now());

        Course savedCourse=    courseRepo.save(course);

        return new ArchiveCourseResponse(
                savedCourse.getId(),
                savedCourse.getTitle(),
                savedCourse.getUpdatedAt(),
                savedCourse.getStatus()
        );




    }
}
