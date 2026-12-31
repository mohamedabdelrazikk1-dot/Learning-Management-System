package com.ROUTE.LMS_SERVICE.Entity;

import com.ROUTE.LMS_SERVICE.Enums.COHORTS_STATUS;
import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

@Entity
@Table(name = "COHORTS")
@Getter
@Setter
@NoArgsConstructor
public class Cohort {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="COHORT_ID")
    private long id;
    @Column(name = "NAME", nullable = false,length = 150)
    private String name;
    @Column(name = "START_DATE", nullable = false)
    private LocalDateTime startDate;

    @Column(name = "END_DATE", nullable = false)
    private LocalDateTime endDate;
    @Column(name = "CAPACITY", nullable = false)
    private int capacity;
    @Column(name = "STATUS", nullable = false,length = 30)
    @Enumerated(EnumType.STRING)
    private COHORTS_STATUS status=COHORTS_STATUS.OPEN;

    @ManyToOne(fetch = FetchType.LAZY,optional = false)
    @JoinColumn(
            name = "COURSE_ID",
            nullable = false
    )
    private Course course;

    @OneToMany(mappedBy = "cohort")
    List<Enrollment> enrollments;

}
