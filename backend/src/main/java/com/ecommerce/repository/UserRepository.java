// This file extends JpaRepository so Spring gives us automated SQL functions for the User table.
package com.ecommerce.repository;

import com.ecommerce.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    // Finds a user by their email address if it exists
    Optional<User> findByEmail(String email);
}
