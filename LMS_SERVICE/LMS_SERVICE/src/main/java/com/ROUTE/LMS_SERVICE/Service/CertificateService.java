package com.ROUTE.LMS_SERVICE.Service;

import com.ROUTE.LMS_SERVICE.DTOs.VerifyCertificateResponse;
import com.ROUTE.LMS_SERVICE.Entity.Certificate;
import com.ROUTE.LMS_SERVICE.Exceptions.ApiException;
import com.ROUTE.LMS_SERVICE.Repository.CertificateRepo;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor

public class CertificateService {
    private CertificateRepo certificateRepo;

    public VerifyCertificateResponse findByVerificationCode(String verificationCode) {

        Certificate certificate=certificateRepo.findByVerificationCode(verificationCode.toUpperCase()).orElseThrow(

                ()-> new ApiException(
                        "Not found",
                        HttpStatus.NOT_FOUND,
                        "Certificate with verification code " + verificationCode + " not found"
                )
        );

        return new VerifyCertificateResponse(
                certificate.getEnrollment().getStudent().getFullName(),
                certificate.getEnrollment().getCohort().getCourse().getTitle(),
                certificate.getFinalGrade(),
                certificate.getIssuedAt()
        );



    }
}
