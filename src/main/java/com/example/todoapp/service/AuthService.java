package com.example.todoapp.service;

import com.example.todoapp.dto.LoginRequestDto;
import com.example.todoapp.dto.SignupRequestDto;
import com.example.todoapp.dto.TokenResponseDto;
import com.example.todoapp.model.UserModel;
import com.example.todoapp.repository.UserRepository;
import com.example.todoapp.util.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    // Create - Register new user
    public UserModel registerUser(SignupRequestDto req) {
        if (userRepository.existsByUsername(req.getUsername())) {
            throw new RuntimeException("Username already exists");
        }
        if (userRepository.existsByEmail(req.getEmail())) {
            throw new RuntimeException("Email already exists");
        }
        UserModel user = new UserModel();
        user.setUsername(req.getUsername());
        user.setEmail(req.getEmail());
        user.setPassword(passwordEncoder.encode(req.getPassword()));
        user.setCreatedAt(LocalDateTime.now());
        user.setUpdatedAt(LocalDateTime.now());
        UserModel saved = userRepository.save(user);
        saved.setPassword(null);
        return saved;
    }

    // Read - Get user by username
    public Optional<UserModel> getUserByUsername(String username) {
        return userRepository.findByUsername(username);
    }

    // Read - Get user by email
    public Optional<UserModel> getUserByEmail(String email) {
        return userRepository.findByEmail(email);
    }

    // Delete - Delete user
    public void deleteUser(String id) {
        if (!userRepository.existsById(id)) {
            throw new RuntimeException("User not found with id: " + id);
        }
        userRepository.deleteById(id);
    }

    // Authentication - Login
    public TokenResponseDto login(LoginRequestDto req) {
        UserModel user = userRepository.findByUsername(req.getUsername())
                .orElseThrow(() -> new RuntimeException("Invalid username or password"));

        if (!passwordEncoder.matches(req.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid username or password");
        }

        String token = jwtUtil.generateToken(user.getId(), user.getUsername());
        return new TokenResponseDto(token);
    }

    // Check if user exists
    public boolean userExists(String id) {
        return userRepository.existsById(id);
    }
}
