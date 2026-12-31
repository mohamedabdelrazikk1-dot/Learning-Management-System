package com.ROUTE.LMS_SERVICE.Config;

import com.ROUTE.LMS_SERVICE.Enums.UserRole;
import com.ROUTE.LMS_SERVICE.Security.JWTAuthFilter;
import com.ROUTE.LMS_SERVICE.Service.JwtService;
import com.ROUTE.LMS_SERVICE.Service.UserDetailService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class SecurityConfig {


    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http, JwtService jwtService, UserDetailService userDetailService) throws Exception  {

   return      http.
                authorizeHttpRequests(
                        authorizeRequests ->
                                authorizeRequests
                                        .requestMatchers("/api/v1/auth/register","/api/v1/auth/login","/api/v1/certificates/verify/{code}","/api/v1/users/me")
                                        .permitAll()
                                        .anyRequest().authenticated()
                )
           .csrf(csrf->csrf.disable())
           .httpBasic(Customizer.withDefaults())
           .addFilterBefore(new JWTAuthFilter(jwtService,userDetailService),UsernamePasswordAuthenticationFilter.class)
           .build()

           ;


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
