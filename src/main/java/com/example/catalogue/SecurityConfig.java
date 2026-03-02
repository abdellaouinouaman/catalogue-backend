package com.example.catalogue;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable())  // تعطيل CSRF
                .authorizeHttpRequests(auth -> auth
                        .anyRequest().permitAll() // أي واحد يقدر يشوف أي صفحة
                );

        return http.build();
    }
}