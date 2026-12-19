package com.planck.springboot.cruddemo.dao;

import java.util.List;

import com.planck.springboot.cruddemo.entity.Employee;

/**
 * EmployeeDAO
 */
public interface EmployeeDAO {

  List<Employee> findAll();

  Employee findById(int theId);

  Employee save(Employee theEmployee);

  void deleteById(int theId);
}
