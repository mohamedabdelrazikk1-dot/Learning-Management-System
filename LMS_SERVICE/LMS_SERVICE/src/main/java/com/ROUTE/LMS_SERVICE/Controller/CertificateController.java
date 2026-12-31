package com.ROUTE.LMS_SERVICE.Controller;

import com.ROUTE.LMS_SERVICE.DTOs.VerifyCertificateResponse;
import com.ROUTE.LMS_SERVICE.Service.CertificateService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
@AllArgsConstructor
public class CertificateController {

    private final CertificateService certificateService;
    @GetMapping("/api/v1/certificates/verify/{code}")
    public VerifyCertificateResponse  verifyCertificate( @PathVariable String code){
        return certificateService.findByVerificationCode(code);
    }
}
