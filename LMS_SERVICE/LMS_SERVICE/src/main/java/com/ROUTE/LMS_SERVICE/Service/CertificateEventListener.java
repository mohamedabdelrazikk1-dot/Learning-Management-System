package com.ROUTE.LMS_SERVICE.Service;

import com.ROUTE.LMS_SERVICE.DTOs.CertificateIssued;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class CertificateEventListener {

    @EventListener
    public void handleCertificateIssued(CertificateIssued event) {

        log.info(
                "Certificate issued successfully. Certificate ID: {}, Verification Code: {}, Student ID: {}",
                event.certificateId(),
                event.verificationCode(),
                event.studentId()
        );
    }
}