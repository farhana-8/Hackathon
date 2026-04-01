// This file extends JpaRepository so Spring gives us automated SQL functions for the Order table.
package com.ecommerce.repository;

import com.ecommerce.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {
    
    // Finds all orders belonging to a specific user id
    List<Order> findByUserIdOrderByIdDesc(Long userId);
}
