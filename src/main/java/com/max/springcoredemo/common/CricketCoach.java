package com.max.springcoredemo.common;

import org.springframework.stereotype.Component;

/**
 * CricketCoach
 */
@Component
public class CricketCoach implements Coach {

  public CricketCoach() {
    System.out.println("In constructor: " + getClass().getSimpleName());
  }

  @Override
  public String getDailyWorkout() {
    return "Practice fast bowling for 15 minutes.!!!";
  }
}
