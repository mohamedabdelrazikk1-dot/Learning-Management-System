package com.ROUTE.LMS_SERVICE.DesignPattern;

import com.ROUTE.LMS_SERVICE.Entity.Assignment;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class fixedPenaltyPolicy  implements LateSubmissionPolicy {
    @Override
    public boolean handle(Assignment assignment, LocalDateTime submittedAt) {
        return  submittedAt.isAfter(assignment.getDueAt());
    }
}
