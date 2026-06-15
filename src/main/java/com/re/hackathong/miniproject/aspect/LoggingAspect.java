package com.re.hackathong.miniproject.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Slf4j
@Aspect
@Component
public class LoggingAspect {

    @Before("execution(* com.example.employeemanagement.controller..*(..))")
    public void beforeControllerMethod() {

        log.info("Controller method is being called");
    }

    @AfterReturning(
            pointcut = "execution(* com.example.employeemanagement.service..*(..))",
            returning = "result")
    public void afterReturning(Object result) {

        log.info("Service returned: {}", result);
    }

    @Around("execution(* com.example.employeemanagement.controller..*(..))")
    public Object measureExecutionTime(ProceedingJoinPoint joinPoint) throws Throwable {

        long start = System.currentTimeMillis();

        Object result = joinPoint.proceed();

        long end = System.currentTimeMillis();

        log.info("{} executed in {} ms",
                joinPoint.getSignature().getName(),
                (end - start));

        return result;
    }
}