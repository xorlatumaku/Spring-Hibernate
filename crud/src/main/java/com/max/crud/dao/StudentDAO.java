package com.max.crud.dao;

import com.max.crud.entity.Student;

/**
 * StudentDAO
 */
public interface StudentDAO {

  void save(Student theStudent);

  Student findById(Integer id);
}
