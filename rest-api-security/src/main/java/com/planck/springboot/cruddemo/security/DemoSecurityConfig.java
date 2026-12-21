package com.planck.springboot.cruddemo.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;

/**
 * DemoSecurityConfig
 */
@Configuration
public class DemoSecurityConfig {

  @Bean
  public InMemoryUserDetailsManager userDetailsManager() {

    UserDetails hassabbis = User.builder()
        .username("hassabbis")
        .password("{noop}test123")
        .roles("EMPLOYEE")
        .build();

    UserDetails jumper = User.builder()
        .username("jumper")
        .password("{noop}test123")
        .roles("EMPLOYEE", "MANAGER")
        .build();
    UserDetails dean = User.builder()
        .username("dean")
        .password("{noop}test123")
        .roles("EMPLOYEE", "MANAGER", "ADMIN")
        .build();

    return new InMemoryUserDetailsManager(hassabbis, jumper, dean);
  }
}
