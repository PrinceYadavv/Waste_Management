package com.wastepickup.controller;

import com.wastepickup.dto.LoginRequest;
import com.wastepickup.dto.LoginResponse;
import com.wastepickup.dto.RegisterRequest;
import com.wastepickup.model.User;
import com.wastepickup.service.AuthService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;

    // ✅ Constructor Injection (this is what Spring uses)
    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public User register(@RequestBody RegisterRequest request) {
        return authService.register(request);
    }
    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(
    @RequestBody LoginRequest request) {


    return ResponseEntity.ok(authService.login(request));
    }
   
}