package com.techstore.auth.infrastructure;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            // 🔓 Disable CSRF for stateless REST API (we use JWT, not sessions)
            .csrf(csrf -> csrf.disable())
            
            // 🔐 Allow public access to auth endpoints, protect everything else
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/api/auth/register", "/api/auth/login").permitAll()
                .requestMatchers("/api/auth/**").permitAll()  // Fallback for auth paths
                .requestMatchers("/actuator/health", "/actuator/info").permitAll() // Health checks
                .anyRequest().authenticated() // All other endpoints require login
            )
            
            // 🚫 Disable form login & HTTP basic auth (we use JWT tokens)
            .formLogin(form -> form.disable())
            .httpBasic(basic -> basic.disable())
            
            // 🧭 Stateless session policy (JWT doesn't use server sessions)
            .sessionManagement(session -> 
                session.sessionCreationPolicy(
                    org.springframework.security.config.http.SessionCreationPolicy.STATELESS
                )
            );
            
        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}