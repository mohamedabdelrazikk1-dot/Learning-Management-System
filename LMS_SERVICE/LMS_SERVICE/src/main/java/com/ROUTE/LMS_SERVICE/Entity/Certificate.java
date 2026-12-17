package com.ROUTE.LMS_SERVICE.Entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(
        name = "CERTIFICATES")
@Getter
@Setter
@NoArgsConstructor
public class Certificate {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name ="CERTIFICATE_ID" )
    private long id;
    @OneToOne
    @JoinColumn(name = "ENROLLMENT_ID", nullable = false,unique=true)
    private Enrollment enrollment;
   @Column(name = "VERIFICATION_CODE", nullable = false,unique = true,length = 8)
    private String verificationCode;
   @Column(name = "FINAL_GRADE", nullable = false,precision = 5, scale = 2)
   private BigDecimal finalGrade;
   @Column(name = "ISSUED_AT",nullable = false)
    private LocalDateTime issuedAt;
    @PrePersist
    protected void onCreate() {
        if (issuedAt == null) {
            issuedAt = LocalDateTime.now();
        }
    }
}
