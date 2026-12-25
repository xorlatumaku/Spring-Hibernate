package com.planck.springboot.thymeleafdemo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import jakarta.servlet.http.HttpServletRequest;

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

  // read and add data to the model
  @RequestMapping("/welcomeMessage")
  public String welcomeMessage(HttpServletRequest request, Model model) {

    // read request parameter from the HTML form
    String theName = request.getParameter("studentName");

    // create the message
    String result = "Yello! " + theName;

    // convert the data to uppercase
    theName = theName.toUpperCase();

    // add message to the model
    model.addAttribute("message", result);

    return "helloworld";
  }
}
