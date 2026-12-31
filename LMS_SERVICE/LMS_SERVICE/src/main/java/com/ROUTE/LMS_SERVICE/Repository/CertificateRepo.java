package com.ROUTE.LMS_SERVICE.Repository;

import com.ROUTE.LMS_SERVICE.Entity.Certificate;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CertificateRepo extends JpaRepository<Certificate,Long> {

    boolean existsByVerificationCode(String verificationCode);

    Optional<Certificate> findByVerificationCode(String verificationCode);
}
