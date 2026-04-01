// This file maps HTTP requests for registration and login into the auth service.
package com.ecommerce.controller;

import com.ecommerce.dto.AuthRequest;
import com.ecommerce.dto.AuthResponse;
import com.ecommerce.service.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    // Handles the public customer registration HTTP endpoint
    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(@RequestBody AuthRequest request) {
        AuthResponse response = authService.registerCustomer(request);
        return ResponseEntity.ok(response);
    }

    // Handles the seller registration HTTP endpoint
    @PostMapping("/register-seller")
    public ResponseEntity<AuthResponse> registerSeller(@RequestBody AuthRequest request) {
        AuthResponse response = authService.registerSeller(request);
        return ResponseEntity.ok(response);
    }

    // Handles the universal login HTTP endpoint
    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody AuthRequest request) {
        AuthResponse response = authService.login(request);
        return ResponseEntity.ok(response);
    }
}
