package com.ecommerce.backend.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.ecommerce.backend.entity.User;
import com.ecommerce.backend.repository.UserRepository;
import com.ecommerce.backend.security.JwtUtil;

@Service
public class AuthService {

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public String login(String email, String password) {

    System.out.println("LOGIN SERVICE START");

    User user = userRepository.findByEmail(email)
            .orElseThrow(() -> new RuntimeException("User not found"));

    System.out.println("User found: " + user.getEmail());
    System.out.println("DB Password: " + user.getPassword());

    if (!passwordEncoder.matches(password, user.getPassword())) {
        System.out.println("Password mismatch");
        return "Invalid credentials";
    }

    System.out.println("Password matched");

    return jwtUtil.generateToken(email);
}

    public String register(String name, String email, String password) {

        // check if user already exists
        if (userRepository.findByEmail(email).isPresent()) {
            return "User already exists";
        }

        // create user
        User user = new User();
        user.setName(name);
        user.setEmail(email);
        user.setPassword(passwordEncoder.encode(password)); // encrypt password
        user.setRole("ROLE_USER");

        userRepository.save(user);

        return "User registered successfully";
    }
}