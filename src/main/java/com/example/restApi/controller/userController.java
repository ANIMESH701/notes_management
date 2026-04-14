package com.example.restApi.controller;

import com.example.restApi.model.user;
import com.example.restApi.repository.userRepository;
import com.example.restApi.service.userLogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/user")
public class userController {
    @Autowired
    private userRepository userRepository;
    @Autowired
    private userLogService userLogService;
    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@RequestBody user user) {
        if (userRepository.findByUsername(user.getUsername()).isPresent()) {
            userLogService.log(user.getUsername(), "REGISTER_FAILED", "Username already exists");
            return ResponseEntity.status(HttpStatus.CONFLICT).body("Username already exists");
        }
        userRepository.save(user);
        userLogService.log(user.getUsername(), "REGISTER_SUCCESS", "User registered successfully");
        return ResponseEntity.ok("User registered successfully");
    }

    // GET all users
    @GetMapping
    public List<user> getAllUsers() {
        return userRepository.findAll();
    }
}