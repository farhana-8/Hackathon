// This file handles all the user registration and login business logic.
package com.ecommerce.service;

import com.ecommerce.dto.AuthRequest;
import com.ecommerce.dto.AuthResponse;
import com.ecommerce.entity.User;
import com.ecommerce.repository.UserRepository;
import com.ecommerce.config.JwtUtil;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtUtil jwtUtil) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }

    // Registers a public customer by encoding their password and saving to the database
    public AuthResponse registerCustomer(AuthRequest request) {
        Optional<User> foundUser = userRepository.findByEmail(request.getEmail());
        if (foundUser.isPresent()) {
            throw new RuntimeException("Email is already taken");
        }

        User newUser = new User();
        newUser.setName(request.getName());
        newUser.setEmail(request.getEmail());
        newUser.setPassword(passwordEncoder.encode(request.getPassword()));
        newUser.setRole("CUSTOMER");
        newUser.setCreatedAt(LocalDateTime.now());

        userRepository.save(newUser);

        String token = jwtUtil.generateToken(newUser.getEmail(), newUser.getRole(), newUser.getId());
        return new AuthResponse(
                token,
                newUser.getRole(),
                newUser.getId(),
                newUser.getName(),
                newUser.getEmail(),
                newUser.getPhone(),
                newUser.getAddress()
        );
    }

    // Registers a new seller by encoding their password and assigning SELLER_ADMIN role
    public AuthResponse registerSeller(AuthRequest request) {
        Optional<User> foundUser = userRepository.findByEmail(request.getEmail());
        if (foundUser.isPresent()) {
            throw new RuntimeException("Email is already taken");
        }

        User newUser = new User();
        newUser.setName(request.getName());
        newUser.setEmail(request.getEmail());
        newUser.setPassword(passwordEncoder.encode(request.getPassword()));
        newUser.setRole("SELLER_ADMIN");
        newUser.setPhone(request.getPhone());
        newUser.setCreatedAt(LocalDateTime.now());

        userRepository.save(newUser);

        String token = jwtUtil.generateToken(newUser.getEmail(), newUser.getRole(), newUser.getId());
        return new AuthResponse(
                token,
                newUser.getRole(),
                newUser.getId(),
                newUser.getName(),
                newUser.getEmail(),
                newUser.getPhone(),
                newUser.getAddress()
        );
    }

    // Checks the user password and returns a JWT token if it is correct
    public AuthResponse login(AuthRequest request) {
        Optional<User> foundUser = userRepository.findByEmail(request.getEmail());
        if (foundUser.isEmpty()) {
            throw new RuntimeException("User not found");
        }

        User user = foundUser.get();
        boolean passwordMatches = passwordEncoder.matches(request.getPassword(), user.getPassword());
        if (!passwordMatches) {
            throw new RuntimeException("Invalid password");
        }

        String token = jwtUtil.generateToken(user.getEmail(), user.getRole(), user.getId());
        return new AuthResponse(
                token,
                user.getRole(),
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getPhone(),
                user.getAddress()
        );
    }
}
