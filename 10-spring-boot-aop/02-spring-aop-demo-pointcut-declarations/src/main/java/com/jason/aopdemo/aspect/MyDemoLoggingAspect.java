package com.jason.aopdemo.aspect;

import com.jason.aopdemo.Account;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;

@Aspect
@Component
@Order(2)
public class MyDemoLoggingAspect {

    @Around("execution(* com.jason.aopdemo.service.*.getFortune(..))")
    public Object aroundGetFortune(ProceedingJoinPoint proceedingJoinPoint) throws Throwable {

        // print out the method we are advising on
        String method = proceedingJoinPoint.getSignature().toShortString();
        System.out.println("\n ===>>> Executing @After ( finally ) on method: " + method);

        // get begin timestamp
        long begin = System.currentTimeMillis();

        // now, let's execute the method
        Object result = null;

        try {
            result = proceedingJoinPoint.proceed();
        } catch (Exception exc) {
            //log the exception
            System.out.println(exc.getMessage());

            // give user a custom message
            // result = "Major accident ! But no worries, your private AOP helicopter is on the way!";

            // rethrow exception
            throw  exc;
        }

        // get end timestamp
        long end = System.currentTimeMillis();

        //compute duration and display it
        long duration = end - begin;
        System.out.println("\n ====> Duration: "+ duration/100 + " seconds");

        return result;
    }

    @After("execution(* com.jason.aopdemo.dao.AccountDAO.findAccounts(..))")
    public void afterFinallyFindAccountsAdvice(JoinPoint joinPoint) {

        //print out which method we are advising on
        String method =joinPoint.getSignature().toShortString();
        System.out.println("\n====>>> Executing @After (finally) on method: " + method);

    }


    @AfterThrowing(
            pointcut = "execution(* com.jason.aopdemo.dao.AccountDAO.findAccounts(..))",
            throwing = "exc"
    )
    public void  afterThrowingFindAccountsAdvice(JoinPoint joinPoint, Throwable exc){
        // print out which method we are advising on
        String method = joinPoint.getSignature().toShortString();
        System.out.println("\n =====>>> Executing @AfterThrowing on method: "+ method);

        // log the exception
        System.out.println("\n ====>>> The exception is: " + exc);

    }

    @AfterReturning(
            pointcut = "execution(* com.jason.aopdemo.dao.AccountDAO.findAccounts(..))",
            returning = "result"
    )
    public void afterReturningFindAccountsAdvice(JoinPoint joinPoint, List<Account> result) {

        // print out which method we are advising on
        String method = joinPoint.getSignature().toShortString();
        System.out.println("\n =======>>> Executing @AfterReturning on method:  "+ method);

        // print out the results of the method call
        System.out.println("\n ====>>> result is: " + result);

        // let's post-process the data ... let's modify it :-)

        // convert the account names to uppercase
        convertAccountNamesToUpperCase(result);

        System.out.println("\n ====>>> result is: " + result);


    }

    private void convertAccountNamesToUpperCase(List<Account> result) {
        result.forEach(account -> {
            account.setName(account.getName().toUpperCase());
        });
    }


    // this is where we add of all related advices for logging

    // let's start with an @Before advice

   // @Before("execution(public void addAccount())")
    //@Before("execution(public void com.jason.aopdemo.dao.AccountDAO.addAccount())")
    //@Before("execution(public void add*())")
    //@Before("execution(* add*())")
    //@Before("execution(* add*(com.jason.aopdemo.Account, ..))")
    //@Before("execution(* add*(..))")



    @Before("com.jason.aopdemo.aspect.JasonAopExpression.foraDaoPackageNoGetterSetter()")
    public void beforeAddAccountAdvice(JoinPoint joinPoint){
        System.out.println("\n ===>>> Executing @Before advice on addAccount()");

        //display the method signature
        MethodSignature methodSignature = (MethodSignature) joinPoint.getSignature();

        System.out.println("Method: " + methodSignature);

        //display method arguments

        Object[] args = joinPoint.getArgs();

        Arrays.stream(args).toList().forEach(arg -> {
            System.out.println(arg); // for object -> full path name @ hash number
            if (arg instanceof Account account) {
                //downcast and print Account specific stuff
                System.out.println("account name: "+ account.getName());

                System.out.println("account level: "+ account.getLevel());

            }
        });
    }

}


