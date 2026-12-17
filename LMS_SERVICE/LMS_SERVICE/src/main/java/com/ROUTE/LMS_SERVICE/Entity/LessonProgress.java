package com.ROUTE.LMS_SERVICE.Entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(
        name = "LESSON_PROGRESS"
        ,
        uniqueConstraints = @UniqueConstraint(
                name = "UQ_ENROLLMENT_LESSON",
                columnNames = {"ENROLLMENT_ID","LESSON_ID"}
        )

)
@Getter
@Setter
@NoArgsConstructor
public class LessonProgress {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "PROGRESS_ID")
    private Long id;
    @Column(name = "COMPLETED_AT", nullable = false)
    private LocalDateTime completedAt;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
            name = "ENROLLMENT_ID",
            nullable = false
    )
    private Enrollment enrollment;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
            name = "LESSON_ID",
            nullable = false
    )
    private Lessons lesson;
    @PrePersist
    protected void onCreate() {
        if (completedAt == null) {
            completedAt = LocalDateTime.now();
        }
    }
}
