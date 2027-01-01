package com.planck.springboot.demosecurity.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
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
    UserDetails andrej = User.builder()
        .username("andrej")
        .password("{noop}test@123")
        .roles("EMPLOYEE")
        .build();

    UserDetails kaplan = User.builder()
        .username("kaplan")
        .password("{noop}abc@123")
        .roles("EMPLOYEE", "MANAGER")
        .build();

    UserDetails amodei = User.builder()
        .username("amodei")
        .password("{noop}xyz@123!")
        .roles("EMPLOYEE", "MANAGER", "ADMIN")
        .build();

    return new InMemoryUserDetailsManager(andrej, kaplan, amodei);
  }

  @Bean
  public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
    http.authorizeHttpRequests(configurer -> configurer
        .requestMatchers("/tailwind.css", "/css/**").permitAll()
        .requestMatchers("/").hasRole("EMPLOYEE")
        .requestMatchers("/leaders/**").hasRole("MANAGER")
        .requestMatchers("/systems/**").hasRole("ADMIN")
        .anyRequest().authenticated())
        .formLogin(form -> form
            .loginPage("/showMyLoginPage")
            .loginProcessingUrl("/authenticateTheUser")
            .permitAll())
        .logout(logout -> logout
            .permitAll())
        .exceptionHandling(configurer -> configurer.accessDeniedPage("/access-denied"));

    return http.build();
  }
}
