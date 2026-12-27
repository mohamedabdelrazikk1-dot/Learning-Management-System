package com.ROUTE.LMS_SERVICE.Service;

import com.ROUTE.LMS_SERVICE.DTOs.EnrollmentResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class EnrollmentEventListener {

    @EventListener
    public void handleEnrollmentConfirmed(EnrollmentResponse enrollmentResponse) {
        log.info(
                "Welcome {}! your enrollment", enrollmentResponse.studentName()

        );
    }
}
