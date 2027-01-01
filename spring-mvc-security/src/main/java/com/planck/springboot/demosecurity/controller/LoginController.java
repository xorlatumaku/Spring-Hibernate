package com.planck.springboot.demosecurity.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * LoginController
 */
@Controller
public class LoginController {

  @GetMapping("/showMyLoginPage")
  public String showMyLoginPage() {
    return "plain-login";
  }

  @GetMapping("/access-denied")
  public String showAccessDenied() {
    return "access-denied";
  }
}
