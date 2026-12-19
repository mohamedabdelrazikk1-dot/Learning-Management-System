package com.ROUTE.LMS_SERVICE.Service;

import com.ROUTE.LMS_SERVICE.Entity.Cohort;
import com.ROUTE.LMS_SERVICE.Entity.Course;
import com.ROUTE.LMS_SERVICE.Enums.COHORTS_STATUS;
import com.ROUTE.LMS_SERVICE.Exceptions.ApiException;
import com.ROUTE.LMS_SERVICE.Repository.CohortRepo;
import com.ROUTE.LMS_SERVICE.Repository.EnrollmentRepo;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class EnrollmentService {

    private final CohortRepo cohortRepo;
    private final EnrollmentRepo enrollmentRepo;

    public void Enrollment(long cohortID){

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        UserDetailsService userDetailsService = (UserDetailsService) authentication.getPrincipal();


        Cohort cohort = cohortRepo.findById(cohortID).orElseThrow(

                ()->  new ApiException(
                                "Not Found",
                HttpStatus.NOT_FOUND,
                "Cohort Not Found"
        )
        );
        if(cohort.getStatus()!= COHORTS_STATUS.OPEN){
            throw new ApiException(
                    "COHORT_NOT_OPEN",
                    HttpStatus.CONFLICT,
                    "Cohort Status Not Open"
            );
        }





    }
}
