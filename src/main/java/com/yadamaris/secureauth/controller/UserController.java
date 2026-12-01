package com.yadamaris.secureauth.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.http.ResponseEntity;

import com.yadamaris.secureauth.service.UserService;
import com.yadamaris.secureauth.model.User;
import com.yadamaris.secureauth.dto.RegisterRequest;
import com.yadamaris.secureauth.dto.LoginRequest;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }
    @PostMapping("/register")
public ResponseEntity<?> registerUser(@RequestBody RegisterRequest request) {
    try {
        User user = userService.registerUser(
                request.getUsername(),
                request.getEmail(),
                request.getPassword()
        );

        return ResponseEntity.ok("User registered successfully!");

    } catch (IllegalArgumentException e) {
        return ResponseEntity.badRequest().body(e.getMessage());
    }
}
@PostMapping("/login")
public ResponseEntity<?> loginUser(@RequestBody LoginRequest request) {
    try {
        userService.loginUser(
                request.getUsername(),
                request.getPassword()
        );

        return ResponseEntity.ok("Login successful!");

    } catch (IllegalArgumentException e) {
        return ResponseEntity.badRequest().body(e.getMessage());
    }
}
}
