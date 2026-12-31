package com.planck.springboot.demosecurity.security;

import org.apache.catalina.User;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;

/**
 * DemoSecurityConfig
 */
@Configuration
public class DemoSecurityConfig {

  @Bean
  public InMemoryUserDetailsManager userDetailsManager() {
    UserDetails andrej = User.builder()
        .username("andrej")
        .password("{noop}test@123")
        .roles("EMPLOYEE")
        .build();

    return new InMemoryUserDetailsManager(dario);
  }
}
