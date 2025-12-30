package com.example.ApiGateway.Config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.oauth2.jwt.NimbusReactiveJwtDecoder;
import org.springframework.security.oauth2.jwt.ReactiveJwtDecoder;

import javax.crypto.spec.SecretKeySpec;

@Configuration
public class JwtDecoderConfig {
@Value("${spring.security.oauth2.resourceserver.jwt.secret-key}")
    private String secretKey;

@Bean
    public ReactiveJwtDecoder reactiveJwtDecoder()
{
    return NimbusReactiveJwtDecoder.withSecretKey(new SecretKeySpec(secretKey.getBytes(),"HS256")).build();
}
}
