// This file extends JpaRepository so Spring gives us automated SQL functions for the Product table.
package com.ecommerce.repository;

import com.ecommerce.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {
    // Finds all active products and returns newest first
    List<Product> findByIsActiveTrueOrderByIdDesc();
    // Finds active products in one category and returns newest first
    List<Product> findByCategoryIgnoreCaseAndIsActiveTrueOrderByIdDesc(String category);
    // Finds all products that belong to one seller
    List<Product> findBySellerIdOrderByIdDesc(Long sellerId);
}
