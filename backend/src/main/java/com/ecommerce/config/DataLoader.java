// This file runs automatically when the application starts to ensure pre-seeded admin users and products exist.
package com.ecommerce.config;

import com.ecommerce.entity.User;
import com.ecommerce.entity.Product;
import com.ecommerce.entity.Inventory;
import com.ecommerce.repository.UserRepository;
import com.ecommerce.repository.ProductRepository;
import com.ecommerce.repository.InventoryRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.Optional;

@Component
public class DataLoader implements CommandLineRunner {

    private final UserRepository userRepository;
    private final ProductRepository productRepository;
    private final InventoryRepository inventoryRepository;
    private final PasswordEncoder passwordEncoder;

    public DataLoader(UserRepository userRepository, ProductRepository productRepository, 
                      InventoryRepository inventoryRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.productRepository = productRepository;
        this.inventoryRepository = inventoryRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // Runs immediately on application startup to check the database
    @Override
    public void run(String... args) throws Exception {

        // Check and Seed SELLER_ADMIN
        Optional<User> foundSeller = userRepository.findByEmail("seller@cartify.com");
        User seller;
        if (foundSeller.isEmpty()) {
            seller = new User();
            seller.setName("Seller Admin");
            seller.setEmail("seller@cartify.com");
            seller.setPassword(passwordEncoder.encode("password123"));
            seller.setRole("SELLER_ADMIN");
            seller.setPhone("+91 90000 12000");
            seller.setCreatedAt(LocalDateTime.now());
            seller = userRepository.save(seller);
            System.out.println("Created pre-seeded SELLER_ADMIN");
        } else {
            seller = foundSeller.get();
            if (seller.getPhone() == null || seller.getPhone().isBlank()) {
                seller.setPhone("+91 90000 12000");
                seller = userRepository.save(seller);
            }
        }

        // Check and Seed INVENTORY_ADMIN
        Optional<User> foundAdmin = userRepository.findByEmail("admin@cartify.com");
        if (foundAdmin.isEmpty()) {
            User admin = new User();
            admin.setName("Inventory Admin");
            admin.setEmail("admin@cartify.com");
            admin.setPassword(passwordEncoder.encode("password123"));
            admin.setRole("INVENTORY_ADMIN");
            admin.setPhone("+91 90000 13000");
            admin.setCreatedAt(LocalDateTime.now());
            userRepository.save(admin);
            System.out.println("Created pre-seeded INVENTORY_ADMIN");
        }

        // Check and Seed Initial Products
        if (productRepository.count() == 0) {
            System.out.println("Seeding initial products into the database...");
            
            // Product 1: Electronics
            Product p1 = new Product();
            p1.setName("Wireless Noise-Canceling Headphones");
            p1.setDescription("Premium over-ear headphones with deep bass and active noise cancellation.");
            p1.setPrice(16999.00);
            p1.setCategory("Electronics");
            p1.setSellerId(seller.getId());
            p1.setIsActive(true);
            p1.setImageUrl("https://images.unsplash.com/photo-1505740420928-5e560c06d30e?w=500&q=80");
            p1 = productRepository.save(p1);
            
            Inventory inv1 = new Inventory();
            inv1.setProductId(p1.getId());
            inv1.setQuantity(50);
            inv1.setUpdatedBy(seller.getId());
            inventoryRepository.save(inv1);

            // Product 2: Fashion
            Product p2 = new Product();
            p2.setName("Classic Cotton T-Shirt");
            p2.setDescription("100% organic cotton t-shirt. Comfortable and stylish for everyday wear.");
            p2.setPrice(1499.00);
            p2.setCategory("Fashion");
            p2.setSellerId(seller.getId());
            p2.setIsActive(true);
            p2.setImageUrl("https://images.unsplash.com/photo-1521572163474-6864f9cf17ab?w=500&q=80");
            p2 = productRepository.save(p2);

            Inventory inv2 = new Inventory();
            inv2.setProductId(p2.getId());
            inv2.setQuantity(100);
            inv2.setUpdatedBy(seller.getId());
            inventoryRepository.save(inv2);

            // Product 3: Stationery
            Product p3 = new Product();
            p3.setName("Premium Leather Journal");
            p3.setDescription("Handcrafted leather notebook with 200 pages of thick, lined paper.");
            p3.setPrice(2499.00);
            p3.setCategory("Stationery");
            p3.setSellerId(seller.getId());
            p3.setIsActive(true);
            p3.setImageUrl("https://images.unsplash.com/photo-1544816155-12df9643f363?w=500&q=80");
            p3 = productRepository.save(p3);

            Inventory inv3 = new Inventory();
            inv3.setProductId(p3.getId());
            inv3.setQuantity(30);
            inv3.setUpdatedBy(seller.getId());
            inventoryRepository.save(inv3);
            
            System.out.println("Products and inventory seeded successfully.");
        }
    }
}
