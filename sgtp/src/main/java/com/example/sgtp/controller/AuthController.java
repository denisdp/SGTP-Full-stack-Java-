package com.example.sgtp.controller;

import com.example.sgtp.User;
import com.example.sgtp.dto.LoginRequest;
import com.example.sgtp.dto.RegisterRequest;
import com.example.sgtp.dto.UserResponse;
import com.example.sgtp.service.UserService;
import com.example.sgtp.security.JwtService;
import jakarta.validation.Valid;

import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final UserService userService;
    private final JwtService jwtService;

    public AuthController(UserService userService, JwtService jwtService) {
        this.userService = userService;
        this.jwtService = jwtService;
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
public Map<String, String> login(@RequestBody LoginRequest request) {

    System.out.println("ENTRANDO A MI LOGIN PERSONALIZADO");
    User user = userService.login(
            request.getUsername(),
            request.getPassword()
    );

    //UserResponse response = new UserResponse(
         //   user.getId(),
         //   user.getUsername(),
         //   user.getEmail(),
         //   user.getRole().name(),
         //   user.getCreatedAt()
    //);

    String token = jwtService.generateToken(user);

    return Map.of("token", token);
}
}
