package com.example.EmployeeCrudWithDb.Controller;

import com.example.EmployeeCrudWithDb.Entity.Role;
import com.example.EmployeeCrudWithDb.Entity.User;
import com.example.EmployeeCrudWithDb.Jwt.JwtUtil;
import com.example.EmployeeCrudWithDb.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @PostMapping("/login")
    public String login(@RequestBody User user) {

        User dbUser = userRepository.findByUsername(user.getUsername())
                .orElseThrow(() -> new RuntimeException("Invalid credentials"));

        if (!passwordEncoder.matches(user.getPassword(), dbUser.getPassword())) {
            throw new RuntimeException("Invalid credentials");
        }

        return jwtUtil.generateToken(
                dbUser.getUsername(),
                dbUser.getRole().name()
        );
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody User registerRequest) {

        // 1️⃣ Check if username already exists
        if (userRepository.existsByUsername(registerRequest.getUsername())) {
            return ResponseEntity
                    .status(HttpStatus.CONFLICT)   // 409
                    .body("Username already exists");
        }

        // 2️⃣ Create new user
        User user = new User();
        user.setUsername(registerRequest.getUsername());
        user.setPassword(
                passwordEncoder.encode(registerRequest.getPassword())
        );

        // 3️⃣ Assign default role
        user.setRole(Role.USER);  // default role

        // 4️⃣ Save user
        userRepository.save(user);

        // 5️⃣ Return response
        return ResponseEntity
                .status(HttpStatus.CREATED)   // 201
                .body("User registered successfully");
    }

}

