package com.ROUTE.LMS_SERVICE.Entity;

import com.ROUTE.LMS_SERVICE.Enums.CourseLevel;
import com.ROUTE.LMS_SERVICE.Enums.CourseStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@Table(name = "COURSES")
@Getter
@Setter
@NoArgsConstructor
public class Course {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "COURSE_ID")
    private Long id;
    @Column(name = "TITLE", nullable = false,  unique = true, length = 150)
    private String title;
    @Lob
    @Column(name = "COURSE_DESCRIPTION",nullable = false)
    private String Description;
    @Enumerated(EnumType.STRING)
    @Column(name = "COURSE_LEVEL",nullable = false)
    private CourseLevel Level;

    @Enumerated(EnumType.STRING)
    @Column(name = "COURSE_STATUS",nullable = false)
    private CourseStatus status = CourseStatus.DRAFT;
    @ManyToOne(fetch = FetchType.LAZY,optional = false)
    @JoinColumn(name = "INSTRUCTOR_ID",nullable = false)
    private User instructor;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "PREREQUISITE_ID")
    private Course prerequisite;
    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
          name = "COURSES_TAGS",
            joinColumns = @JoinColumn(name = "COURSE_ID"),
            inverseJoinColumns = @JoinColumn(name = "TAG_ID")
            )
    private Set<Tag> tags=new HashSet<>();
     @OneToMany(mappedBy = "course")
     @OrderBy("orderIndex ASC")
    private List<Lessons> lessons=new ArrayList<>();

    @Column(name = "CREATED_AT", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "UPDATED_AT", nullable = false)
    private LocalDateTime updatedAt;
    @OneToMany(mappedBy = "course", fetch = FetchType.LAZY)
    private List<Cohort> cohorts = new ArrayList<>();
    @PrePersist
    protected void onCreate() {
        LocalDateTime now = LocalDateTime.now();
        if (createdAt == null) {
            createdAt = now;
        }
        if (updatedAt == null) {
            updatedAt = now;
        }
        if (status == null) {
            status = CourseStatus.DRAFT;
        }
    }   @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }




}
