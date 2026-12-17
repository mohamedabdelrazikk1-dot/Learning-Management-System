package com.ROUTE.LMS_SERVICE.Entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "LESSONS")
@Getter
@Setter
@NoArgsConstructor
public class Lessons {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "LESSON_ID")
    private long id;
    @Column(name = "TITLE", nullable = false,length = 200)
    private String title;
    @Column(name = "LESSON_CONTENT", nullable = false)
    @Lob
    private String lesson_content;
    @Column(name = "ORDER_INDEX", nullable = false)
    private int orderIndex;
    @Column(name = "DURATION_MINUTES", nullable = false)
    private int durationMinutes;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "COURSE_ID",nullable = false)
    private Course course;
}
