package com.example.EmployeeCrudWithDb.Config;

import com.example.EmployeeCrudWithDb.Jwt.JwtFilter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
//@EnableWebSecurity
@EnableMethodSecurity(prePostEnabled = true)
public class SecurityConfig {
    @Autowired
    private JwtFilter jwtFilter;
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http)
    {
//        http.csrf(csrf->csrf.disable())
//                .authorizeHttpRequests(auth->auth
//                        .requestMatchers("/auth/login").permitAll()
//                        .requestMatchers(HttpMethod.GET,"/api/employees/**")
//                        .hasAnyRole("ADMIN","USER")
//                        .requestMatchers("/api/employees/**")
//                        .hasRole("ADMIN")
//                        .anyRequest().authenticated()
//                );


        http.csrf(csrf->csrf.disable())
                        .authorizeHttpRequests(auth->auth
                                .requestMatchers("/auth/**").permitAll()
                                .anyRequest().authenticated()
                        );
        http.addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);
        return http.build();
    }
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
