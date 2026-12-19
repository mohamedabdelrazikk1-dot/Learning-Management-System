package com.ROUTE.LMS_SERVICE.Config;

import com.ROUTE.LMS_SERVICE.Enums.UserRole;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {


    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http)  {

   return      http.
                authorizeHttpRequests(
                        authorizeRequests ->
                                authorizeRequests.requestMatchers(HttpMethod.POST,
                                                "/api/v1/courses",
                                                "/api/v1/courses/{id}/lessons",
                                                "/api/v1/courses/{id}/publish",
                                                "/api/v1/courses/{id}/archive"

                                        ).
                                        hasAnyRole(UserRole.ADMIN.name(),UserRole.INSTRUCTOR.name())
                                        .requestMatchers("/api/v1/admin/cohorts","/api/v1/admin/cohorts/{id}/status").hasRole(UserRole.ADMIN.name())
                                        .requestMatchers("/api/v1/auth/register","/api/v1/auth/login")
                                        .permitAll()
                                        .anyRequest().authenticated()
                )
           .csrf(csrf->csrf.disable())
           .httpBasic(Customizer.withDefaults())
           .build();


    }



    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();

    }
    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration authenticationConfiguration) {

      return   authenticationConfiguration.getAuthenticationManager();
    }



}
