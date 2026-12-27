package com.ROUTE.LMS_SERVICE.Controller;

import com.ROUTE.LMS_SERVICE.DTOs.*;
import com.ROUTE.LMS_SERVICE.Service.CohortService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping
@AllArgsConstructor
public class CohortController {

    private final CohortService cohortService;
  @PostMapping("/api/v1/admin/cohorts")
  @PreAuthorize("hasRole('ADMIN')")
  public OpenCohortResponse publishCourse(@RequestBody @Valid OpenCohortRequest openCohortRequest){
  return     cohortService.openCohort(openCohortRequest);
  }
  @PreAuthorize("hasRole('ADMIN')")
  @PatchMapping("/api/v1/admin/cohorts/{id}/status")
    public UpdateCohortStatusResponse changeStatus(@RequestBody @Valid UpdateCohortStatusRequest updateCohortStatusRequest, @PathVariable long id){

      return  cohortService.UpdateCohortStatus(updateCohortStatusRequest,id);
  }


}
