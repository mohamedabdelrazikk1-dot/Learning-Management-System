package com.ROUTE.LMS_SERVICE.Entity;

import com.ROUTE.LMS_SERVICE.Enums.LatePolicy;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@Table(
        name = "ASSIGNMENTS"
)
@Entity
@NoArgsConstructor
public class Assignment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ASSIGNMENT_ID")
    private long id ;
    @Column(name = "TITLE", nullable = false,length = 200)
    private String title;
    @Column(name = "DESCRIPTION", nullable = false)
    @Lob
    private String description;
    @Column(name = "MAX_SCORE", nullable = false)
    private int maxScore;
    @Column(name = "DUE_AT",nullable = false)
    private LocalDateTime dueAt;
    @Column(name = "LATE_POLICY", nullable = false)
    @Enumerated(EnumType.STRING)
    private LatePolicy latePolicy;
    @Column(name = "PENALTY_PERCENT")
    private Integer penalty;
    @ManyToOne(fetch = FetchType.LAZY,optional = false)
    @JoinColumn(
            name="COHORT_ID",
            nullable = false
    )
    private Cohort cohort;


}
