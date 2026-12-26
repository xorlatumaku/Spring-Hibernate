package com.planck.springboot.thymeleafdemo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.planck.springboot.thymeleafdemo.model.Student;

/**
 * StudentController
 */
@Controller
public class StudentController {

  @GetMapping("/showStudentForm")
  public String showForm(Model theModel) {

    // create a student object
    Student theStudent = new Student();

    // add student object to the model
    theModel.addAttribute("student", theStudent);

    return "student-form";
  }
}
