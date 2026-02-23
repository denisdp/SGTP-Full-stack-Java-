package com.example.sgtp.controller;

import com.example.sgtp.User;
import com.example.sgtp.dto.LoginRequest;
import com.example.sgtp.dto.RegisterRequest;
import com.example.sgtp.dto.UserResponse;
import com.example.sgtp.service.UserService;

import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final UserService userService;

    public AuthController(UserService userService){
        this.userService = userService;
    }

    @PostMapping("/register")
public ResponseEntity<UserResponse> register(@Valid @RequestBody RegisterRequest request) {

    User user = userService.registerUser(
            request.getUsername(),
            request.getEmail(),
            request.getPassword()
    );

    UserResponse response = new UserResponse(
            user.getId(),
            user.getUsername(),
            user.getEmail(),
            user.getRole().name(),
            user.getCreatedAt()
    );

    return ResponseEntity.ok(response);
}
@PostMapping("/login")
public ResponseEntity<UserResponse> login(@Valid @RequestBody LoginRequest request) {

    User user = userService.login(
            request.getUsername(),
            request.getPassword()
    );

    UserResponse response = new UserResponse(
            user.getId(),
            user.getUsername(),
            user.getEmail(),
            user.getRole().name(),
            user.getCreatedAt()
    );

    return ResponseEntity.ok(response);
}
}
