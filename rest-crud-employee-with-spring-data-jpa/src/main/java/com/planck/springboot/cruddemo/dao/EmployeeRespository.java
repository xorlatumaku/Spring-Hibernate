package com.planck.springboot.cruddemo.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.planck.springboot.cruddemo.entity.Employee;

/**
 * EmployeeRespository
 */
public interface EmployeeRespository extends JpaRepository<Employee, Integer> {

}
