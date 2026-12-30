package com.ROUTE.LMS_SERVICE.tests;

import com.ROUTE.LMS_SERVICE.Service.GradeService;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;


import java.math.BigDecimal;
import java.util.List;


public class CalculatorTest {
    @Test
    void shouldCalculatorGradeCorrectly(){

        GradeService gradeService = new GradeService();

        BigDecimal result= gradeService.calculateGrade(
               List.of(BigDecimal.valueOf(80)),
                List.of(BigDecimal.valueOf(100))
        );
        assertEquals(
                new BigDecimal("80.00"),
                result
        );

    }
    @Test
    void shouldRoundGradeCorrectly() {

        GradeService gradeService = new GradeService();
        BigDecimal result= gradeService.calculateGrade(
                List.of(BigDecimal.valueOf(2)),
                List.of(BigDecimal.valueOf(3))
        );
        assertEquals(
                new BigDecimal("66.67"),
                result
        );

    }

    @Test
    void shouldReturn100ForFullMarks() {

        GradeService gradeService = new GradeService();

        BigDecimal result = gradeService.calculateGrade(
                List.of(BigDecimal.valueOf(100)),
                List.of(BigDecimal.valueOf(100))
        );

        assertEquals(new BigDecimal("100.00"), result);
    }
 @Test
    void shouldReturnZeroScore(){
        GradeService gradeService = new GradeService();

        BigDecimal result = gradeService.calculateGrade(
                List.of(BigDecimal.valueOf(0)),
                List.of(BigDecimal.valueOf(100))
        );

        assertEquals(new BigDecimal("0.00"), result);
    }

    @Test
    void shouldCountMissingSubmissionAsZero(){
        GradeService gradeService = new GradeService();

        BigDecimal result = gradeService.calculateGrade(
                List.of(
                        BigDecimal.valueOf(80),
                        BigDecimal.valueOf(100),
                        BigDecimal.valueOf(0)

                ),
                List.of(BigDecimal.valueOf(100),
                        BigDecimal.valueOf(100),
                        BigDecimal.valueOf(50)
                )
        );

        assertEquals(new BigDecimal("72.00"), result);
    }




}
