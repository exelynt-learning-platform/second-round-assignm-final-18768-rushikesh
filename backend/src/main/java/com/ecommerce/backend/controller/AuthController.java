package com.ecommerce.backend.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ecommerce.backend.dto.LoginRequest;
import com.ecommerce.backend.dto.RegisterRequest;
import com.ecommerce.backend.service.AuthService;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    // ✅ Register API
    @PostMapping("/register")
    public String register(@RequestBody RegisterRequest request) {

        System.out.println("REGISTER HIT"); // debug

        return authService.register(
                request.getName(),
                request.getEmail(),
                request.getPassword()
        );
    }

    // ✅ Login API
    @PostMapping("/login")
    public String login(@RequestBody LoginRequest request) {

        System.out.println("LOGIN HIT"); // 🔥 debug line

        return authService.login(
                request.getEmail(),
                request.getPassword()
        );
    }
}