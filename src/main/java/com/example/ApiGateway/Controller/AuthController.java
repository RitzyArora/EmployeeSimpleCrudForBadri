package com.example.ApiGateway.Controller;

import com.example.ApiGateway.Jwt.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {
    @Autowired
    JwtUtil jwtUtil;
    @PostMapping("/login")
    public String login()
    {
        return jwtUtil.generateToken("Test1");
    }
}
