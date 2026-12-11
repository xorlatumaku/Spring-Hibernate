package com.max.springcoredemo.common;

/**
 * SwimCoach
 */
public class SwimCoach {

  public SwimCoach() {
    System.out.println("In constructor: " + getClass().getSimpleName());
  }

  @Override
  public String getDailyWorkout() {
    return "Swim 1000 meters as a warm up";
  }
}
