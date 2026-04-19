package com.example.todo_api.common.aop;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Around;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class LoggingAspect {

    @Around("execution(* com.example.todo_api..service..*.*(..))")
    public Object logExecution(ProceedingJoinPoint joinPoint) throws Throwable {

        long start = System.currentTimeMillis();

        String methodName = joinPoint.getSignature().getName(); 
        System.out.println("開始: " + methodName);

        try {
            Object result = joinPoint.proceed();

            long end = System.currentTimeMillis();
            System.out.println("終了: " + methodName + " " + (end - start) + "ms");

            return result;

        } catch (Exception e) {

            System.out.println("例外発生: " + methodName);
            throw e;
        }
    }
}

    