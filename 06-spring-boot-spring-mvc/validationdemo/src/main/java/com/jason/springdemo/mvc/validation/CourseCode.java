package com.jason.springdemo.mvc.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;


@Constraint(validatedBy =  CourseCodeConstraintValidator.class)
@Target({ElementType.METHOD, ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
public @interface CourseCode {
    // @Retention(RetentionPolicy.RUNTIME)  : keep active on runtime

    // define default course code
    public String value() default "LUV";
    // define default error message
    public String message() default "must start with LUV";

    // define default group <- need example
    public Class<?>[] groups() default {}; // Group: can group related constraints

    // define default payload <- need example
    public Class<? extends Payload>[] payload() default {};
    //Payloads: provide custom details about validation failure
    //(severity level, error code etc )
}
