package com.neuralnetwork.aop;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import java.util.Arrays;

/**
 * AOP Aspect pour la journalisation
 * Enregistre tous les appels de méthodes et leurs résultats
 */
@Aspect
public class LoggingAspect {

    @Pointcut("execution(* com.neuralnetwork..*.*(..)) && !within(com.neuralnetwork.aop..*)")
    public void allMethods() {}

    @Before("allMethods()")
    public void logBefore(JoinPoint joinPoint) {
        String methodName = joinPoint.getSignature().getName();
        String className = joinPoint.getTarget().getClass().getSimpleName();
        Object[] args = joinPoint.getArgs();

        System.out.println("[LOG-BEFORE] " + className + "." + methodName +
                          "(" + Arrays.toString(args) + ")");
    }

    @After("allMethods()")
    public void logAfter(JoinPoint joinPoint) {
        String methodName = joinPoint.getSignature().getName();
        String className = joinPoint.getTarget().getClass().getSimpleName();

        System.out.println("[LOG-AFTER] " + className + "." + methodName + " - Execution complètement");
    }

    @Around("allMethods()")
    public Object logAround(ProceedingJoinPoint proceedingJoinPoint) throws Throwable {
        long startTime = System.currentTimeMillis();

        Object result = proceedingJoinPoint.proceed();

        long endTime = System.currentTimeMillis();
        long duration = endTime - startTime;

        String methodName = proceedingJoinPoint.getSignature().getName();
        String className = proceedingJoinPoint.getTarget().getClass().getSimpleName();

        System.out.println("[LOG-TIMING] " + className + "." + methodName +
                          " - Durée: " + duration + "ms");

        return result;
    }

    @AfterThrowing(pointcut = "allMethods()", throwing = "exception")
    public void logAfterThrowing(JoinPoint joinPoint, Throwable exception) {
        String methodName = joinPoint.getSignature().getName();
        String className = joinPoint.getTarget().getClass().getSimpleName();

        System.out.println("[LOG-ERROR] " + className + "." + methodName +
                          " - Exception: " + exception.getMessage());
    }
}

