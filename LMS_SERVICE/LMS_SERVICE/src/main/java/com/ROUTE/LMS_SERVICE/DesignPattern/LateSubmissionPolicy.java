package com.ROUTE.LMS_SERVICE.DesignPattern;

import com.ROUTE.LMS_SERVICE.Entity.Assignment;
import com.ROUTE.LMS_SERVICE.Entity.Submission;

import java.time.LocalDateTime;

public interface LateSubmissionPolicy {

    boolean handle(Assignment assignment, LocalDateTime submittedAt);
}
