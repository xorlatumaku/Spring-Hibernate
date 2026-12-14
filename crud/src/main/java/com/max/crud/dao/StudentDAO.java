package com.max.crud.dao;

import java.util.List;

import com.max.crud.entity.Student;

/**
 * StudentDAO
 */
public interface StudentDAO {

  void save(Student theStudent);

  Student findById(Integer id);

  List<Student> findAll();

  List<Student> findByLastName(String theLastName);

  void update(Student theStudent);
}
