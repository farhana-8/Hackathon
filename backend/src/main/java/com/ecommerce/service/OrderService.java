// This file manages order placement and inventory deduction securely.
package com.ecommerce.service;

import com.ecommerce.dto.OrderRequest;
import com.ecommerce.dto.OrderItemRequest;
import com.ecommerce.entity.Inventory;
import com.ecommerce.entity.Order;
import com.ecommerce.entity.OrderItem;
import com.ecommerce.entity.Product;
import com.ecommerce.repository.InventoryRepository;
import com.ecommerce.repository.OrderItemRepository;
import com.ecommerce.repository.OrderRepository;
import com.ecommerce.repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;
    private final InventoryRepository inventoryRepository;
    private final ProductRepository productRepository;

    // This constructor receives the repositories needed by the order service
    public OrderService(OrderRepository orderRepository, OrderItemRepository orderItemRepository,
                        InventoryRepository inventoryRepository, ProductRepository productRepository) {
        this.orderRepository = orderRepository;
        this.orderItemRepository = orderItemRepository;
        this.inventoryRepository = inventoryRepository;
        this.productRepository = productRepository;
    }

    // Places an order, recalculates stock, and creates order items safely inside a transaction
    @Transactional
    public Order placeOrder(OrderRequest request) {
        if (request.getUserId() == null) {
            throw new RuntimeException("User is required to place an order.");
        }
        if (request.getShippingAddress() == null || request.getShippingAddress().isBlank()) {
            throw new RuntimeException("Shipping address is required.");
        }
        if (request.getItems() == null || request.getItems().isEmpty()) {
            throw new RuntimeException("Cart is empty.");
        }

        // Step 1: Pre-check everything and calculate total price
        double totalPrice = 0.0;
        
        for (int i = 0; i < request.getItems().size(); i++) {
            OrderItemRequest currentItem = request.getItems().get(i);
            
            // Validate Product
            Optional<Product> foundProduct = productRepository.findById(currentItem.getProductId());
            if (foundProduct.isEmpty()) {
                throw new RuntimeException("Product ID " + currentItem.getProductId() + " does not exist.");
            }
            
            // Validate Inventory
            Optional<Inventory> foundInventory = inventoryRepository.findById(currentItem.getProductId());
            if (foundInventory.isEmpty()) {
                throw new RuntimeException("Inventory data missing for item " + currentItem.getProductId());
            }
            
            // Check stock level
            Inventory inventoryRecord = foundInventory.get();
            if (inventoryRecord.getQuantity() < currentItem.getQuantity()) {
                throw new RuntimeException("Insufficient stock for product id " + currentItem.getProductId());
            }

            // Price calculation
            totalPrice = totalPrice + (foundProduct.get().getPrice() * currentItem.getQuantity());
        }

        // Step 2: Create the main order block
        Order newOrder = new Order();
        newOrder.setUserId(request.getUserId());
        newOrder.setShippingAddress(request.getShippingAddress());
        newOrder.setTotalPrice(totalPrice);
        newOrder.setStatus("CONFIRMED");
        newOrder.setCreatedAt(LocalDateTime.now());
        Order savedOrder = orderRepository.save(newOrder);

        // Step 3: Deduct stock and save the individual order items
        for (int i = 0; i < request.getItems().size(); i++) {
            OrderItemRequest currentItem = request.getItems().get(i);
            Product product = productRepository.findById(currentItem.getProductId()).get();
            Inventory inventoryRecord = inventoryRepository.findById(currentItem.getProductId()).get();

            // Deduct the inventory quantity and update it
            int leftoverStock = inventoryRecord.getQuantity() - currentItem.getQuantity();
            inventoryRecord.setQuantity(leftoverStock);
            inventoryRepository.save(inventoryRecord);

            // Create Order Item record mapped to the main order
            OrderItem newOrderItem = new OrderItem();
            newOrderItem.setOrderId(savedOrder.getId());
            newOrderItem.setProductId(product.getId());
            newOrderItem.setQuantity(currentItem.getQuantity());
            newOrderItem.setPrice(product.getPrice());
            orderItemRepository.save(newOrderItem);
        }

        return savedOrder;
    }

    // Gets all orders for a specific user ID
    public List<Order> getUserOrders(Long userId) {
        return orderRepository.findByUserIdOrderByIdDesc(userId);
    }
}
