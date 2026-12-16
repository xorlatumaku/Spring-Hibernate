package com.max.demo.rest;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.max.demo.entity.Student;

/**
 * StudentRestController
 */

@RestController
@RequestMapping("/api")
public class StudentRestController {

  // define endpoint for "/students" - return a list of students
  @GetMapping("/students")
  public List<Student> getStudents() {

    List<Student> theStudents = new ArrayList<>();

    theStudents.add(new Student("Albert", "Einstein"));
    theStudents.add(new Student("Jennifer", "Doudna"));
    theStudents.add(new Student("Demis", "Hassabis"));
    return theStudents;
  }
}
