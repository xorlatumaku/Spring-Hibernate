package com.planck.springboot.cruddemo.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;

/**
 * Employee
 */
@Entity
@Table(name = "employee")
public class Employee {

  // define fields

  private int id;

  private String firstName;

  private String lastName;

  private String email;

}
