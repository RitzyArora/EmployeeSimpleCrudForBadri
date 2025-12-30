package com.example.ApiGateway.Config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.reactive.EnableWebFluxSecurity;
import org.springframework.security.config.web.server.ServerHttpSecurity;
import org.springframework.security.web.server.SecurityWebFilterChain;

@Configuration
@EnableWebFluxSecurity
public class SecurityConfig {
    @Bean
    SecurityWebFilterChain filterChain(ServerHttpSecurity http)
    {
        http.csrf(ServerHttpSecurity.CsrfSpec::disable)
                .authorizeExchange(ex->ex
                        .pathMatchers("/auth/**").permitAll()
                        .anyExchange().authenticated()).oauth2ResourceServer(oauth->oauth.jwt(jwt->{}));
        return http.build();
    }
}
