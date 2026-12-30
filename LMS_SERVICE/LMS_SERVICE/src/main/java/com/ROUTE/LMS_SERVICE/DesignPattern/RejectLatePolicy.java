package com.ROUTE.LMS_SERVICE.DesignPattern;

import com.ROUTE.LMS_SERVICE.Entity.Assignment;
import com.ROUTE.LMS_SERVICE.Exceptions.ApiException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
@Component
public class RejectLatePolicy implements LateSubmissionPolicy {
    @Override
    public boolean handle(Assignment assignment, LocalDateTime submittedAt) {

        if (submittedAt.isAfter(assignment.getDueAt())){
            throw new ApiException(
                    "DEADLINE_PASSED",
                    HttpStatus.UNPROCESSABLE_CONTENT,
                    "DEADLINE_PASSED"
            );
        }
        return false;
    }
}
