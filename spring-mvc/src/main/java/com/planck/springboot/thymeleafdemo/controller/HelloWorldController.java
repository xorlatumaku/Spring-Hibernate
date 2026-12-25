package com.planck.springboot.thymeleafdemo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * HelloWorldController
 */
@Controller
public class HelloWorldController {

  // showForm controller
  @GetMapping("/showForm")
  public String showForm() {
    return "helloworld-form";
  }

  // processForm controller
  @RequestMapping("/processForm")
  public String processForm() {
    return "helloworld";
  }

  // read and add data to the model
  @PostMapping("/welcomeMessage")
  public String welcomeMessage(@RequestParam("studentName") String theName, Model model) {

    // convert the data to uppercase
    theName = theName.toUpperCase();

    // create the message
    String result = "Yello! " + theName;

    // add message to the model
    model.addAttribute("message", result);

    return "helloworld";
  }
}
