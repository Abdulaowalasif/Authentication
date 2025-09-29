package com.example.demo.controllers;

import com.example.demo.entity.UserEntity;
import com.example.demo.repositories.UserRepo;
import com.example.demo.util.JwtUtil;
import com.example.demo.util.TokenBlacklistService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthControllers {

    private final UserRepo repo;
    private final JwtUtil util;
    private final PasswordEncoder encoder;
    private final AuthenticationManager manager;
    private final TokenBlacklistService tokenBlacklistService;

    public AuthControllers(UserRepo repo, JwtUtil util, PasswordEncoder encoder, AuthenticationManager manager, TokenBlacklistService tokenBlacklistService) {
        this.repo = repo;
        this.util = util;
        this.encoder = encoder;
        this.manager = manager;
        this.tokenBlacklistService = tokenBlacklistService;
    }

    @PostMapping("/register")
    public ResponseEntity<Map<String, Object>> registerUser(@RequestBody UserEntity user) {
        if (repo.findByEmail(user.getEmail()).isPresent()) {
            return new ResponseEntity<>(Map.of("error", "Email already exists"), HttpStatus.BAD_REQUEST);
        }

        user.setPassword(encoder.encode(user.getPassword()));
        UserEntity saved = repo.save(user);

        Map<String, Object> response = new HashMap<>();
        response.put("id", saved.getId());
        response.put("email", saved.getEmail());
        response.put("message", "User registered successfully");

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @PostMapping("/login")
    public ResponseEntity<Map<String, String>> loginUser(@RequestBody UserEntity user) {
        manager.authenticate(
                new UsernamePasswordAuthenticationToken(user.getEmail(), user.getPassword())
        );

        String token = util.generateToken(user.getEmail());

        return new ResponseEntity<>(Map.of("access", token), HttpStatus.OK);
    }

    @PostMapping("/logout")
    public ResponseEntity<Map<String, String>> logoutUser(@RequestHeader("Authorization") String authHeader) {
        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            String token = authHeader.substring(7);
            tokenBlacklistService.blacklistToken(token);
        }
        return ResponseEntity.ok(Map.of("message", "Logged out successfully"));
    }

}