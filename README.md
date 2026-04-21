https://sonar.server.examly.io/dashboard?id=iamneo-production-2_dfeefadfdcbfffa346133715cedcbfacdbcone&codeScope=overall


package com.examly.springapp.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

    http
            .csrf(csrf -> csrf.disable())
            .authorizeHttpRequests(auth -> auth

    .requestMatchers(
                    "/api/user/register",
                    "/api/user/login",
                    "/api/user"
                ).permitAll()

    .anyRequest().permitAll()
            );

    return http.build();
    }
}
