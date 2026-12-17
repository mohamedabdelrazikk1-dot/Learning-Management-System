package com.ROUTE.LMS_SERVICE.Controller;

import com.ROUTE.LMS_SERVICE.DTOs.OpenCohortRequest;
import com.ROUTE.LMS_SERVICE.DTOs.OpenCohortResponse;
import com.ROUTE.LMS_SERVICE.DTOs.UpdateCohortStatusRequest;
import com.ROUTE.LMS_SERVICE.DTOs.UpdateCohortStatusResponse;
import com.ROUTE.LMS_SERVICE.Service.CohortService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping
@AllArgsConstructor
public class CohortController {

    private final CohortService cohortService;
  @PostMapping("/api/v1/admin/cohorts")
  public OpenCohortResponse publishCourse(@RequestBody @Valid OpenCohortRequest openCohortRequest){
  return     cohortService.openCohort(openCohortRequest);
  }

  @PatchMapping("/api/v1/admin/cohorts/{id}/status")
    public UpdateCohortStatusResponse changeStatus(@RequestBody @Valid UpdateCohortStatusRequest updateCohortStatusRequest, @PathVariable long id){

      return  cohortService.UpdateCohortStatus(updateCohortStatusRequest,id);
  }
}
