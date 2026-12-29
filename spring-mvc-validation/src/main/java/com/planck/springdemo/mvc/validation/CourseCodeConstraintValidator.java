package com.planck.springdemo.mvc.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

/**
 * CourseCodeConstraintValidator
 */
public class CourseCodeConstraintValidator implements ConstraintValidator<CourseCode, String> {

  private String coursePrefix;

  @Override
  public void initialize(CourseCode theCourseCode) {
    coursePrefix = theCourseCode.value();
  }

  @Override
  public boolean isValid(String theCode, ConstraintValidatorContext theconstraintValidatorContext) {
    boolean result;

    if (theCode != null) {
      result = theCode.startsWith(coursePrefix);

    } else {
      result = true;
    }
    return result;
  }
}
