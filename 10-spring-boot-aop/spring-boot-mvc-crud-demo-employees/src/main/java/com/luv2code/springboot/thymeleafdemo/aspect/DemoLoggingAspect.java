package com.luv2code.springboot.thymeleafdemo.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.logging.Logger;

@Aspect
@Component
public class DemoLoggingAspect {

    //set up logger
    private Logger myLogger = Logger.getLogger(getClass().getName());

    @Pointcut("execution(* com.luv2code.springboot.thymeleafdemo.controller.*.*(..))")
    private void forControllerPackage(){}

    @Pointcut("execution(* com.luv2code.springboot.thymeleafdemo.service.*.*(..))")
    private void forServicePackage(){}

    @Pointcut("execution(* com.luv2code.springboot.thymeleafdemo.dao.*.*(..))")
    private void forDaoPackage(){}

    @Pointcut("forControllerPackage() || forServicePackage() || forDaoPackage() ")
    private void forAppFlow(){}

    @Before("forAppFlow()")
    public void before(JoinPoint joinPoint) {
        // display method we are calling
        String method = joinPoint.getSignature().toShortString();
        myLogger.info("====>> in @Before: calling method: " + method);

        // display the arguments to the method
        Arrays.stream(joinPoint.getArgs()).toList().forEach(arg -> {
            myLogger.info("===>>> argument:" + arg);
        });

    }

    @AfterReturning( pointcut =  "forAppFlow()", returning =  "theResult")
    public void afterReturning(JoinPoint joinPoint, Object theResult) {
        // display method we are returning from
        String theMethod = joinPoint.getSignature().toShortString();
        myLogger.info("=====>>> in @AfterReturning: from method: " + theMethod);

        // display data returned
        myLogger.info("====>> result: " + theResult);
    }
}
