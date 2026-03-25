package com.example.bookbank.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity httpSecurity) throws Exception {


            return httpSecurity
                    .csrf(csrf -> csrf.disable())
                    .cors(cors -> {})
                    .authorizeHttpRequests(auth ->
                            auth.requestMatchers("/api/auth/register","/api/auth/login","/api/books/**","/api/issues/borrow","/api/**","/api/issues/**","/api/issues/return/**").permitAll()
                                    .requestMatchers("/admin/**").hasRole("ADMIN")
                                    .requestMatchers("/user/**").hasRole("USER")
                                    //.requestMatchers("/admin/**").hasAuthority("ROLE_ADMIN")
                                    .anyRequest().authenticated()).build();




    }
    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration configuration){
        return configuration.getAuthenticationManager();
    }
}