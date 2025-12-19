package com.example.EmployeeCrudWithDb.Jwt;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import java.util.Date;

@Component
public class JwtUtil {
    private final String SECRET_KEY="my-secret-key-which-should-be-very-long-very-long-should-be-the-key-otherwise-it-will-give-problem-in-encoding";

    public String generateToken(String username,String role)
    {
        return Jwts.builder()
                .setSubject(username)
                .claim("role",role)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis()+1000*60*60))
                .signWith(Keys.hmacShaKeyFor(SECRET_KEY.getBytes()), SignatureAlgorithm.HS512)
                .compact();
    }

    public String extractUsername(String token)
    {
        return getClaims(token).getSubject();
    }

    public String extractRole(String token)
    {
        return getClaims(token).get("role",String.class);
    }
    private Claims getClaims(String token)
    {
        return Jwts.parserBuilder()
                .setSigningKey(SECRET_KEY.getBytes())
                .build()
                .parseClaimsJws(token)
                .getBody();
    }


}
