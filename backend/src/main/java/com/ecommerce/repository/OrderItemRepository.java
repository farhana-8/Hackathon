// This file extends JpaRepository for automated SQL functions for the OrderItem table.
package com.ecommerce.repository;

import com.ecommerce.entity.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {
    
    // Finds all items that belong to a specific order ID
    List<OrderItem> findByOrderId(Long orderId);
}
