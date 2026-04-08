package com.klu.controller;

import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import com.klu.config.JwtUtil;
import com.klu.dto.AuthResponse;
import com.klu.dto.LoginRequest;
import com.klu.dto.RegisterRequest;
import com.klu.model.User;
import com.klu.repo.UserRepo;

import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:5173")
public class AuthController {

    @Autowired
    private AuthenticationManager authManager;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private UserRepo repo;

    @Autowired
    private PasswordEncoder encoder;

    @PostMapping("/register")
    public Map<String, String> register(@Valid @RequestBody RegisterRequest req) {
        Optional<User> existingUser = repo.findByUsername(req.getUsername());
        if (existingUser.isPresent()) {
            throw new RuntimeException("Username already exists");
        }

        User user = new User();
        user.setUsername(req.getUsername());
        user.setPassword(encoder.encode(req.getPassword()));
        user.setRole(req.getRole() != null && !req.getRole().isBlank() ? req.getRole() : "USER");

        repo.save(user);

        return Map.of(
            "message", "User Registered Successfully",
            "username", user.getUsername(),
            "role", user.getRole()
        );
    }

    @PostMapping("/login")
    public Map<String, String> login(@Valid @RequestBody LoginRequest req) {
        authManager.authenticate(
            new UsernamePasswordAuthenticationToken(req.getUsername(), req.getPassword())
        );

        User user = repo.findByUsername(req.getUsername())
            .orElseThrow(() -> new RuntimeException("User not found"));

        List<String> roles = Collections.singletonList(user.getRole());
        String token = jwtUtil.generateToken(user.getUsername(), roles);

        return Map.of(
            "token", token,
            "username", user.getUsername(),
            "role", user.getRole()
        );
    }

    @GetMapping("/oauth-success")
    public void oauthSuccess(HttpServletResponse response, Authentication authentication) throws IOException {
        String username = authentication.getName();
        Optional<User> userOpt = repo.findByUsername(username);

        User user;
        if (userOpt.isEmpty()) {
            user = new User();
            user.setUsername(username);
            user.setPassword("");
            user.setRole("USER");
            repo.save(user);
        } else {
            user = userOpt.get();
        }

        String token = jwtUtil.generateToken(
            user.getUsername(),
            Collections.singletonList(user.getRole())
        );

        response.sendRedirect(
            "http://localhost:5173/oauth-success?token=" + token +
            "&username=" + user.getUsername() +
            "&role=" + user.getRole()
        );
    }

    @PostMapping("/refresh")
    public AuthResponse refresh(@RequestHeader("Authorization") String header) {
        if (header == null || !header.startsWith("Bearer ")) {
            throw new RuntimeException("Invalid Authorization header");
        }

        String token = header.substring(7);
        String username = jwtUtil.extractUsername(token);
        List<String> roles = jwtUtil.extractRoles(token);

        String newToken = jwtUtil.generateToken(username, roles);

        return new AuthResponse(newToken);
    }
}