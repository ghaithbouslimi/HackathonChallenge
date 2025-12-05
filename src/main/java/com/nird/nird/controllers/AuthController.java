package com.nird.nird.controllers;

import com.nird.nird.DTO.AuthResponse;
import com.nird.nird.DTO.LoginRequest;
import com.nird.nird.DTO.SignupRequest;
import com.nird.nird.configurations.JwtUtil;
import com.nird.nird.entity.User;
import com.nird.nird.entity.VerificationToken;
import com.nird.nird.model.Role;
import com.nird.nird.repository.UserRepository;
import com.nird.nird.repository.VerificationTokenRepository;
import com.nird.nird.service.EmailVerificationService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final UserRepository users;
    private final PasswordEncoder encoder;
    private final JwtUtil jwtUtil;
    private final AuthenticationManager authManager;
    private  final EmailVerificationService emailVerificationService;
    private final VerificationTokenRepository tokens;

    public AuthController(UserRepository users,
                          PasswordEncoder encoder,
                          JwtUtil jwtUtil,
                          AuthenticationManager authManager, EmailVerificationService emailVerificationService, VerificationTokenRepository tokens) {
        this.users = users;
        this.encoder = encoder;
        this.jwtUtil = jwtUtil;
        this.authManager = authManager;
        this.emailVerificationService = emailVerificationService;
        this.tokens = tokens;
    }

    @PostMapping("/signup")

    public AuthResponse signup(@RequestBody SignupRequest req) {
        if (users.existsByEmail(req.email)) {
            throw new RuntimeException("Email already in use");
        }
        Role role = Role.valueOf(req.role.toUpperCase());
        User u = new User(req.username, req.email, encoder.encode(req.password), role);
        u.setEnabled(false);
        users.save(u);

        emailVerificationService.sendVerificationEmail(u);

        return new AuthResponse("pending", u.getEmail(), u.getRole().name());
    }


    @GetMapping("/verify")
    public String verifyEmail(@RequestParam String token) {
        VerificationToken vt = tokens.findByToken(token)
                .orElseThrow(() -> new RuntimeException("Invalid token"));

        if (vt.getExpiryDate().isBefore(LocalDateTime.now())) {
            throw new RuntimeException("Token expired");
        }

        User u = vt.getUser();
        u.setEnabled(true);
        users.save(u);

        return "Email verified successfully!";
    }


    @PostMapping("/login")
    public AuthResponse login(@RequestBody LoginRequest req) {
        // authenticate using email + password
        authManager.authenticate(new UsernamePasswordAuthenticationToken(req.email, req.password));

        // find user by email
        User u = users.findByEmail(req.email)
                .orElseThrow(() -> new RuntimeException("User not found with email: " + req.email));

        // generate JWT with email as subject
        String token = jwtUtil.generateToken(u.getEmail(), u.getRole().name());
        return new AuthResponse(token, u.getEmail(), u.getRole().name());
    }

//    @PostMapping("/forgot-password")
//    public String forgotPassword(@RequestBody Map<String, String> body) {
//        String email = body.get("email");
//        User user = users.findByEmail(email)
//                .orElseThrow(() -> new RuntimeException("User not found"));
//        passwordResetService.sendResetEmail(user);
//        return "Reset email sent!";
//    }


    }


