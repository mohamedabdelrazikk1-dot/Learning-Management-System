package com.ROUTE.LMS_SERVICE.AOP;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Slf4j
public class Aop {
     @Around("execution(* com.ROUTE.LMS_SERVICE.Service..*(..))")
    public Object logExecutionTime(ProceedingJoinPoint joinPoint) throws Throwable {

        long startTime=System.nanoTime();
        try {
            return joinPoint.proceed();
        }
        finally {
            long endTime=System.nanoTime();
            long duration=(endTime-startTime)/1_000_000;

            if(duration>500){
               log.warn(
                       "Slow service : {} took {} ms ",
                       joinPoint.getSignature().getName(),
                       duration
               );

            }
        }


    }
}
