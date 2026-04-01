// This file provides product related HTTP routes directly from the product service.
package com.ecommerce.controller;

import com.ecommerce.dto.ProductResponse;
import com.ecommerce.entity.Product;
import com.ecommerce.service.ProductService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService productService;

    // This constructor receives the product service used by the controller
    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    // Retrieves all products over HTTP
    @GetMapping
    public ResponseEntity<List<ProductResponse>> getAllProducts(@RequestParam(required = false) String category) {
        List<ProductResponse> list = productService.getAllProducts(category);
        return ResponseEntity.ok(list);
    }

    // Retrieves only the products that belong to the logged-in seller
    @GetMapping("/mine")
    public ResponseEntity<List<ProductResponse>> getMyProducts(Authentication authentication) {
        List<ProductResponse> list = productService.getProductsForSeller(authentication.getName());
        return ResponseEntity.ok(list);
    }

    // Allows the Seller Admin to upload a new product
    @PostMapping
    public ResponseEntity<ProductResponse> createProduct(@RequestBody Product product, Authentication authentication) {
        ProductResponse newProduct = productService.createProduct(product, authentication.getName());
        return ResponseEntity.ok(newProduct);
    }

    // Updates an identified product for the logged-in seller
    @PutMapping("/{id}")
    public ResponseEntity<ProductResponse> updateProduct(@PathVariable Long id, @RequestBody Product product, Authentication authentication) {
        ProductResponse updatedProduct = productService.updateProduct(id, product, authentication.getName());
        return ResponseEntity.ok(updatedProduct);
    }

    // Deletes an identified product from the database
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteProduct(@PathVariable Long id, Authentication authentication) {
        productService.deleteProduct(id, authentication.getName());
        return ResponseEntity.ok("Deleted successfully.");
    }
}
