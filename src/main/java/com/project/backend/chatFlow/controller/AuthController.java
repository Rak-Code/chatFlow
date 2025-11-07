package com.project.backend.chatFlow.controller;

import com.project.backend.chatFlow.dto.AuthRequest;
import com.project.backend.chatFlow.dto.AuthResponse;
import com.project.backend.chatFlow.entity.User;
import com.project.backend.chatFlow.enums.Role;
import com.project.backend.chatFlow.repository.UserRepository;
import com.project.backend.chatFlow.util.JwtTokenProvider;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenProvider jwtTokenProvider;

    public AuthController(AuthenticationManager authenticationManager,
                          UserRepository userRepository,
                          PasswordEncoder passwordEncoder,
                          JwtTokenProvider jwtTokenProvider) {
        this.authenticationManager = authenticationManager;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtTokenProvider = jwtTokenProvider;
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody AuthRequest req) {
        if (userRepository.existsByUsername(req.getUsername())) {
            return ResponseEntity.badRequest().body("Username already taken");
        }
        User user = User.builder()
                .username(req.getUsername())
                .password(passwordEncoder.encode(req.getPassword()))
                .role(Role.ROLE_USER)
                .build();
        userRepository.save(user);
        return ResponseEntity.ok("User registered");
    }

    @PostMapping("/login")
    public ResponseEntity<Object> login(@RequestBody AuthRequest req) {
        try {
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(req.getUsername(), req.getPassword())
            );
            // if authentication successful, generate token
            User user = userRepository.findByUsername(req.getUsername()).orElseThrow();
            Role userRole = user.getRole() != null ? user.getRole() : Role.ROLE_USER;
            String role = userRole.name();
            String token = jwtTokenProvider.createToken(req.getUsername(), role);
            return ResponseEntity.ok((Object) new AuthResponse(token));
        } catch (BadCredentialsException ex) {
            return ResponseEntity.status(401).body((Object) "Invalid username/password");
        }
    }
}
