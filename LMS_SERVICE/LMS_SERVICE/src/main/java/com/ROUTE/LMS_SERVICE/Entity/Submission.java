package com.ROUTE.LMS_SERVICE.Entity;

import com.ROUTE.LMS_SERVICE.Enums.SubmissionStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(
        name = "SUBMISSIONS"
        ,
        uniqueConstraints = @UniqueConstraint(
                name = "UQ_ASSIGNMENT_STUDENT",
                columnNames = {"ASSIGNMENT_ID","STUDENT_ID"}
        )

)
@Getter
@Setter
@NoArgsConstructor
public class Submission {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "SUBMISSION_ID")
    private long id ;
    @ManyToOne(fetch = FetchType.LAZY,optional = false)
    @JoinColumn(
            name = "ASSIGNMENT_ID",
            nullable = false
    )
    private Assignment assignment;
    @ManyToOne(fetch = FetchType.LAZY,optional = false)
    @JoinColumn(
            name = "STUDENT_ID",
            nullable = false
    )
    private User student;
    @Column(name = "CONTENT", nullable = false)
    @Lob
    private String content ;
    @Column(name = "SUBMITTED_AT", nullable = false)
    private LocalDateTime submittedAt;
    @Column(name = "LATE")
    @Convert(converter = BooleanToIntegerConverter.class)
    private Boolean late;
    @Column(name = "SCORE")
    private BigDecimal score;
    @Column(name = "FINAL_SCORE")
    private BigDecimal finalSCore;
    @Lob
    @Column(name = "FEEDBACK")
    private String feedback;
    @Column(name = "STATUS", nullable = false)
    @Enumerated(EnumType.STRING)
    private SubmissionStatus status=SubmissionStatus.SUBMITTED;



}
