package com.example.UserService.Controller;


import com.example.UserService.Entity.User;
import com.example.UserService.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {
@Autowired
    UserRepository userRepository;

@PostMapping
    public User createUser(@RequestBody User user)
{
    return userRepository.save(user);
}
@GetMapping
    public List<User> getAllUser()
{
    return userRepository.findAll();
}
    @GetMapping("{id}")
    public User getUserById(@PathVariable Long id)
    {
        return userRepository.findById(id).orElseThrow();
    }
}
