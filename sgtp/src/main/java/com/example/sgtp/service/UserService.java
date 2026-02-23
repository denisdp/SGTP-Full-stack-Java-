package com.example.sgtp.service;

import com.example.sgtp.User;
import com.example.sgtp.Role;
import com.example.sgtp.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.security.crypto.password.PasswordEncoder;
import com.example.sgtp.exception.InvalidCredentialsException;
import com.example.sgtp.exception.UserNotFoundException;

import java.time.LocalDateTime;

@Service
public class UserService {
    
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
    this.userRepository = userRepository;
    this.passwordEncoder = passwordEncoder;
    }

    public User registerUser(String username, String email, String password){
        if (userRepository.existsByUsername(username)){
            throw new RuntimeException("El usuario ya existe");
        }

        if (userRepository.existsByEmail(email)){
            throw new RuntimeException("El email ya existe");
        }

        User user = new User();
        user.setUsername(username);
        user.setEmail(email);
        user.setPassword(passwordEncoder.encode(password));
        user.setRole(Role.USER);
        user.setCreatedAt(LocalDateTime.now());

        return userRepository.save(user);
    }
    public User login(String username, String rawPassword) {

    User user = userRepository.findByUsername(username)
            .orElse(null);

    if (user == null || !passwordEncoder.matches(rawPassword, user.getPassword())) {
        throw new InvalidCredentialsException("Invalid credentials");
    }

    return user;
}
    private final PasswordEncoder passwordEncoder;
}
