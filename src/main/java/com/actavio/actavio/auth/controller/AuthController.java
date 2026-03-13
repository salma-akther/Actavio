package com.actavio.actavio.auth.controller;


import com.actavio.actavio.auth.dto.SignUpRequest;
import com.actavio.actavio.auth.dto.LoginRequest;
import com.actavio.actavio.auth.model.User;
import com.actavio.actavio.auth.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    // ---------------- Sign-Up ----------------
    @PostMapping("/signup")
    public ResponseEntity<String> signUp(@RequestBody SignUpRequest request) {
        User user = userService.registerUser(
                request.username(),
                request.email(),
                request.password()
        );

        return ResponseEntity.ok("User registered. Check your email for verification link.");
    }

    // ---------------- Email-Verifikation ----------------
    @GetMapping("/verify")
    public ResponseEntity<String> verifyEmail(@RequestParam("token") String token) {
        boolean verified = userService.verifyToken(token);

        if (verified) return ResponseEntity.ok("Email successfully verified.");
        return ResponseEntity.badRequest().body("Invalid or expired token.");
    }

    // ---------------- Login ----------------
    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody LoginRequest request) {
        boolean success = userService.login(request.usernameOrEmail(), request.password());

        if (success) return ResponseEntity.ok("Login successful.");
        return ResponseEntity.badRequest().body("Invalid credentials or email not verified.");
    }
}
