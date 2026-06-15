package com.multicategory.backend.config;

import com.multicategory.backend.security.JwtFilter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
public class SecurityConfig {

    @Autowired
    private JwtFilter jwtFilter;

    @Bean
    SecurityFilterChain securityFilterChain(
            HttpSecurity http
    ) throws Exception {

    	http
        .cors(cors -> {})
        .csrf(csrf -> csrf.disable())

                .authorizeHttpRequests(auth -> auth

                		.requestMatchers(
                			    "/user/signin",
                			    "/user/signup",
                			    "/products",
                			    "/wishlist/**",
                			    "/swagger-ui/**",
                			    "/v3/api-docs/**"
                			).permitAll()

                        .requestMatchers("/admin/**")
                        .hasRole("ADMIN")

                        .anyRequest()
                        .authenticated()
                )

                .addFilterBefore(
                        jwtFilter,
                        UsernamePasswordAuthenticationFilter.class
                );

        return http.build();
    }
}