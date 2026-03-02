package com.lookup.springlookup.aoplab;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class ExecutionAspect {

    @Around("@annotation(com.lookup.springlookup.aoplab.TrackExecution)")
    public Object track(ProceedingJoinPoint joinPoint) throws Throwable {

        long start = System.currentTimeMillis();

        System.out.println("---- AOP BEFORE ----");
        System.out.println("Method: " + joinPoint.getSignature());
        System.out.println("Thread: " + Thread.currentThread().getName());

        try {
            Object result = joinPoint.proceed();

            long end = System.currentTimeMillis();

            System.out.println("---- AOP AFTER ----");
            System.out.println("Execution time: " + (end - start) + "ms");

            return result;

        } catch (Throwable ex) {
            System.out.println("---- AOP EXCEPTION ----");
            throw ex;
        }
    }
}