package com.planck.springboot.cruddemo.service;

import java.util.List;

import com.planck.springboot.cruddemo.entity.Employee;

/**
 * EmployeeService
 */
public interface EmployeeService {

  List<Employee> findAll();

  Employee findById(int theId);

  Employee save(Employee theEmployee);

  void deleteById(int theId);
}
