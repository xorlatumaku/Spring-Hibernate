package com.planck.springdemo.mvc;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * CustomerController
 */
@Controller
public class CustomerController {

  @GetMapping("/")
  public String showForm(Model theModel) {
    theModel.addAttribute("customer", new Customer());
    return "customer-form";
  }
}
