package com.planck.springboot.thymeleafdemo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

/**
 * HelloWorldController
 */
@Controller
public class HelloWorldController {

  // showForm controller
  @RequestMapping("/showForm")
  public String showForm() {
    return "helloworld-form";
  }

  // processForm controller
  @RequestMapping("/processForm")
  public String processForm() {
    return "helloworld";
  }
}
