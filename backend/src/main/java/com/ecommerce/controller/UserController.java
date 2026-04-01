package com.ecommerce.controller;

import com.ecommerce.dto.AuthResponse;
import com.ecommerce.dto.ProfileUpdateRequest;
import com.ecommerce.entity.User;
import com.ecommerce.repository.UserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserRepository userRepository;

    public UserController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // GET /api/users/{id}
    @GetMapping("/{id}")
    public ResponseEntity<AuthResponse> getUserProfile(@PathVariable Long id) {
        Optional<User> foundUser = userRepository.findById(id);
        if (foundUser.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        User user = foundUser.get();
        AuthResponse response = new AuthResponse(
                null, // No token needed here
                user.getRole(),
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getPhone(),
                user.getAddress()
        );
        return ResponseEntity.ok(response);
    }

    // PUT /api/users/{id}/profile
    @PutMapping("/{id}/profile")
    public ResponseEntity<AuthResponse> updateProfile(@PathVariable Long id, @RequestBody ProfileUpdateRequest request) {
        Optional<User> foundUser = userRepository.findById(id);
        if (foundUser.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        User user = foundUser.get();
        if (request.getName() != null) {
            user.setName(request.getName());
        }
        if (request.getPhone() != null) {
            user.setPhone(request.getPhone());
        }
        if (request.getAddress() != null) {
            user.setAddress(request.getAddress());
        }

        userRepository.save(user);

        AuthResponse response = new AuthResponse(
                null,
                user.getRole(),
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getPhone(),
                user.getAddress()
        );
        return ResponseEntity.ok(response);
    }
}
