package com.example.todoapp.controller;

import com.example.todoapp.dto.LoginRequestDto;
import com.example.todoapp.dto.SignupRequestDto;
import com.example.todoapp.dto.TokenResponseDto;
import com.example.todoapp.model.UserModel;
import com.example.todoapp.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthService authService;

    // Create - POST
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody SignupRequestDto user) {
        try {
            UserModel createdUser = authService.registerUser(user);
            return ResponseEntity.status(HttpStatus.CREATED).body(createdUser);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(Map.of("error", e.getMessage()));
        }
    }

    // Authentication - POST
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequestDto loginRequest) {
        try {
            TokenResponseDto token = authService.login(loginRequest);
            return ResponseEntity.ok(token);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("error", e.getMessage()));
        }
    }
}
