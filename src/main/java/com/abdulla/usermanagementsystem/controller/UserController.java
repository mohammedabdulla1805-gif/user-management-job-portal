package com.abdulla.usermanagementsystem.controller;
import com.abdulla.usermanagementsystem.security.JwtUtil;

import com.abdulla.usermanagementsystem.model.User;
import com.abdulla.usermanagementsystem.service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@CrossOrigin
public class UserController {

    private final UserService service;
    private final JwtUtil jwtUtil;

    public UserController(UserService service, JwtUtil jwtUtil) {
        this.service = service;
        this.jwtUtil = jwtUtil;
    }


    // Register
    @PostMapping("/register")
    public User register(@RequestBody User user) {
        return service.register(user);
    }

    // Login
    @PostMapping("/login")
    public String login(@RequestBody User user) {
        String email = service.login(user.getEmail(), user.getPassword());
        if (email != null) {
            return jwtUtil.generateToken(email);
        }
        return "Invalid Credentials";
    }


    // Get all users
    @GetMapping
    public List<User> getAllUsers() {
        return service.getAllUsers();
    }
}

