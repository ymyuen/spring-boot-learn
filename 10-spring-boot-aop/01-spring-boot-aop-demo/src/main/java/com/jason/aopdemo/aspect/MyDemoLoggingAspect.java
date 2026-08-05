package com.jason.aopdemo.aspect;

import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class MyDemoLoggingAspect {
    // this is where we add of all related advices for logging

    // let's start with an @Before advice

   // @Before("execution(public void addAccount())")
    //@Before("execution(public void com.jason.aopdemo.dao.AccountDAO.addAccount())")
    //@Before("execution(public void add*())")
    //@Before("execution(* add*())")
    //@Before("execution(* add*(com.jason.aopdemo.Account, ..))")
    //@Before("execution(* add*(..))")
    @Before("execution(* com.jason.aopdemo.dao.*.*(..))")
    public void beforeAddAccountAdvice(){
        System.out.println("\n ===>>> Executing @Before advice on addAccount()");
    }
}
