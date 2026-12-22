package com.planck.springboot.cruddemo.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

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

  @Bean
  public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

    http.authorizeHttpRequests(configurer -> configurer
        .requestMatchers(HttpMethod.GET, "/members").hasRole("EMPLOYEE")
        .requestMatchers(HttpMethod.GET, "/members/**").hasRole("EMPLOYEE")
        .requestMatchers(HttpMethod.POST, "/members").hasRole("MANAGER")
        .requestMatchers(HttpMethod.PUT, "/members/**").hasRole("MANAGER")
        .requestMatchers(HttpMethod.PATCH, "/members/**").hasRole("MANAGER")
        .requestMatchers(HttpMethod.DELETE, "/members/**").hasRole("ADMIN"));

    // use HTTP Basic authentication
    http.httpBasic(Customizer.withDefaults());

    /*
     * disable Cross Site Request Forgery (CSRF)
     * not required for stateless REST APIs
     * that use POST, PUT, DELETE and/or PATCH
     */
    http.csrf(csrf -> csrf.disable());

    return http.build();
  }
}
