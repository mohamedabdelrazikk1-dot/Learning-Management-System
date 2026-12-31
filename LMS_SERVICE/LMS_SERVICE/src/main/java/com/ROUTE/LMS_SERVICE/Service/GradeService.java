package com.ROUTE.LMS_SERVICE.Service;

import com.ROUTE.LMS_SERVICE.Entity.Enrollment;
import com.ROUTE.LMS_SERVICE.Enums.EnrollmentStatus;
import com.ROUTE.LMS_SERVICE.Exceptions.ApiException;
import com.ROUTE.LMS_SERVICE.Repository.AssignmentRepo;
import com.ROUTE.LMS_SERVICE.Repository.CohortRepo;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

@Service

public class GradeService {
    public BigDecimal calculateGrade(List<BigDecimal> StudentFinalScores, List<BigDecimal> AllCohortsAssignmentsScores){

        BigDecimal finalScores= StudentFinalScores.stream()
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal allCohortsAssignmentsScores = AllCohortsAssignmentsScores.stream()
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        if(allCohortsAssignmentsScores.compareTo(BigDecimal.ZERO) == 0){
            throw new IllegalArgumentException("All Cohorts Assignment Scores cannot be zero");
        }


        return finalScores.multiply(BigDecimal.valueOf(100)).
               divide(allCohortsAssignmentsScores, 2, RoundingMode.HALF_UP);




    }


}
