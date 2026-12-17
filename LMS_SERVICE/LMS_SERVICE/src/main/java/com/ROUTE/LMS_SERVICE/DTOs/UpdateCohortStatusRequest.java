package com.ROUTE.LMS_SERVICE.DTOs;

import com.ROUTE.LMS_SERVICE.Enums.COHORTS_STATUS;
import jakarta.validation.constraints.NotNull;

public record UpdateCohortStatusRequest(
        @NotNull
        COHORTS_STATUS status

) {
}
