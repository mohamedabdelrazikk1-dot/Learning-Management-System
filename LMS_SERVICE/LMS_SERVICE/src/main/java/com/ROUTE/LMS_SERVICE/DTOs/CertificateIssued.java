package com.ROUTE.LMS_SERVICE.DTOs;

public record CertificateIssued(
        Long certificateId,
        String verificationCode,
        Long studentId
) {}