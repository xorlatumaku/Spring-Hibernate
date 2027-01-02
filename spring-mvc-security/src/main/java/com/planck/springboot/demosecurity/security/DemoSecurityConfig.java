package com.planck.springboot.demosecurity.security;

import javax.sql.DataSource;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.provisioning.JdbcUserDetailsManager;
import org.springframework.security.provisioning.UserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

/**
 * DemoSecurityConfig
 */
@Configuration
public class DemoSecurityConfig {

  @Bean
  public UserDetailsManager userDetailsManager(DataSource dataSource) {

    JdbcUserDetailsManager jdbcUserDetailsManager = new JdbcUserDetailsManager(dataSource);

    // define query to retrieve a user by username
    jdbcUserDetailsManager.setUsersByUsernameQuery(
        "select user_id, pw, active from members where user_id=?");

    // define query to retrieve the authorities/roles by username
    jdbcUserDetailsManager.setAuthoritiesByUsernameQuery(
        "select user_id, role from roles where user_id=?");

    return jdbcUserDetailsManager;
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

  /*
   * @Bean
   * public InMemoryUserDetailsManager userDetailsManager() {
   * UserDetails andrej = User.builder()
   * .username("andrej")
   * .password("{noop}test@123")
   * .roles("EMPLOYEE")
   * .build();
   * 
   * UserDetails kaplan = User.builder()
   * .username("kaplan")
   * .password("{noop}abc@123")
   * .roles("EMPLOYEE", "MANAGER")
   * .build();
   * 
   * UserDetails amodei = User.builder()
   * .username("amodei")
   * .password("{noop}xyz@123!")
   * .roles("EMPLOYEE", "MANAGER", "ADMIN")
   * .build();
   * 
   * return new InMemoryUserDetailsManager(andrej, kaplan, amodei);
   * }
   */

}
