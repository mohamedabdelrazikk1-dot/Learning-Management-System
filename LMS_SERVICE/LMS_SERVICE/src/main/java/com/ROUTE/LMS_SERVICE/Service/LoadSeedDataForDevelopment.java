package com.ROUTE.LMS_SERVICE.Service;

import com.ROUTE.LMS_SERVICE.Entity.Cohort;
import com.ROUTE.LMS_SERVICE.Entity.Course;
import com.ROUTE.LMS_SERVICE.Entity.Lessons;
import com.ROUTE.LMS_SERVICE.Entity.User;
import com.ROUTE.LMS_SERVICE.Enums.COHORTS_STATUS;
import com.ROUTE.LMS_SERVICE.Enums.CourseLevel;
import com.ROUTE.LMS_SERVICE.Enums.UserRole;
import com.ROUTE.LMS_SERVICE.Repository.CohortRepo;
import com.ROUTE.LMS_SERVICE.Repository.CourseRepo;
import com.ROUTE.LMS_SERVICE.Repository.LessonRepo;
import com.ROUTE.LMS_SERVICE.Repository.UserREpo;
import jakarta.annotation.PostConstruct;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Profile;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
@Profile("dev")
@AllArgsConstructor
@Slf4j
public class LoadSeedDataForDevelopment {
    private final UserREpo userRepository;
    private final CourseRepo courseRepository;
    private final LessonRepo lessonRepository;
    private final CohortRepo cohortRepository;
    private final PasswordEncoder passwordEncoder;

    @PostConstruct
    public void seedUsers() {

        if (userRepository.count() > 0) {
            log.info("Users Table already exist");
            log.info("Users count: {}", userRepository.count());
            return;
        } else {
            for (int i = 0; i < 5; i++) {
                User user = new User();
                user.setPhone("0127764186" + i);
                user.setRole(UserRole.STUDENT);
                user.setFullName("Student " + i);
                user.setEmail("student" + i + "@gmail.com");
                user.setPassword(passwordEncoder.encode("12345678" + i + "pass"));
                userRepository.save(user);
                log.info("Users after seeding: {}", userRepository.count());
            }

            for (int i = 0; i < 2; i++) {
                User user = new User();
                user.setPhone("0127764186" + i);
                user.setRole(UserRole.INSTRUCTOR);
                user.setFullName("Instructor " + i);
                user.setEmail("Instructor" + i + "@gmail.com");
                user.setPassword(passwordEncoder.encode("12345678" + i + "pass"));
                userRepository.save(user);
                log.info("Instructor after seeding: {}", userRepository.count());
            }

            User user = new User();
            user.setPhone("01277641866");
            user.setRole(UserRole.ADMIN);
            user.setFullName("Mohamed");
            user.setEmail("Admin@gmail.com");
            user.setPassword(passwordEncoder.encode("Mohamed123"));
            userRepository.save(user);
            log.info("ADMIN saved");


        }
    }
    @PostConstruct
    public void seedCoursesWithLessons() {
        if (courseRepository.count()>0){
            log.info("Course Table already exist");
            return;
        }
        else {

            User instructor1 = userRepository.findByEmail("Instructor0@gmail.com").orElseThrow();
            User instructor2 = userRepository.findByEmail("Instructor1@gmail.com").orElseThrow();

            for (int i =0; i<3;i++){
                Course course = new Course();
                course.setTitle("Course " + i);
                course.setDescription("Course desc " + i);
                course.setLevel(CourseLevel.BEGINNER);
                course.setInstructor(i%2==0?instructor1:instructor2);
                Course savedCourse=   courseRepository.save(course);
                for(int j =1; j<=3;j++){
                    Lessons lesson = new Lessons();
                    lesson.setTitle("Lesson " + j);
                    lesson.setDurationMinutes(45);
                    lesson.setLesson_content("Java Spring Boot " + j);
                    lesson.setOrderIndex(j);
                    lesson.setCourse(savedCourse);
                    lessonRepository.save(lesson);

                }
            }
        }
    }
    @PostConstruct
    public void seedCohort() {
        if (cohortRepository.count()>0){
            log.info("Cohort Table already exist");
        }
        else {
            Course course = courseRepository.findById(8L).orElseThrow();
            Cohort cohort=new Cohort();
            cohort.setName("C48 2027");
            cohort.setCapacity(12);
            cohort.setStatus(COHORTS_STATUS.OPEN);
            cohort.setEndDate(LocalDateTime.of(2027,10,5,2,45));
            cohort.setStartDate(LocalDateTime.of(2026,10,5,2,45));
            cohort.setCourse(course);
            cohortRepository.save(cohort);
            log.info("Cohort after seeding: {}", cohortRepository.count());
        }
    }

}
