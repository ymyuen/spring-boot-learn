package com.jason.springdemo.mvc.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class CourseCodeConstraintValidator implements ConstraintValidator<CourseCode, String> {
    private String coursePrefix;

    @Override
    public void initialize(CourseCode theCourseCode) {
        this.coursePrefix = theCourseCode.value();
    }

    @Override
    public boolean isValid(String s, ConstraintValidatorContext constraintValidatorContext) {
        // place additional error message on constraintValidatorContext
        boolean result;
        if (s != null)
            result = s.startsWith(this.coursePrefix);
        else
            result = true;
        // In the beginning stages , the 's' would be null .
        // Need to check null for the beginning stages
        return result;
    }
}
