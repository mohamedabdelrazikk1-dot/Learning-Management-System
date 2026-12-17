package com.ROUTE.LMS_SERVICE.Entity;

import com.ROUTE.LMS_SERVICE.Enums.EnrollmentStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "ENROLLMENTS"
        ,
        uniqueConstraints = @UniqueConstraint(
                name = "UQ_STUDENT_COHORT",
                columnNames = {"STUDENT_ID", "COHORT_ID"}
        )
)
@Getter
@Setter
@NoArgsConstructor
public class Enrollment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="ENROLLMENT_ID")
    private long id ;
@Enumerated(EnumType.STRING)
@Column(name = "STATUS", nullable = false)
  private EnrollmentStatus enrollmentStatus=EnrollmentStatus.ACTIVE;
@Column(name="ENROLLED_AT", nullable = false)
 private LocalDateTime enrolledAt;

@Column(name = "FINAL_GRADE")
    private BigDecimal finalGrade;
@ManyToOne(fetch = FetchType.LAZY)
@JoinColumn(
        name = "STUDENT_ID",
        nullable = false
)
    private User student;

@ManyToOne(fetch = FetchType.LAZY)
@JoinColumn(
        name = "COHORT_ID",
        nullable = false
)
    private Cohort cohort;

}
