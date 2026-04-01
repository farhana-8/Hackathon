// This file manages all business logic related to products.
package com.ecommerce.service;

import com.ecommerce.dto.ProductResponse;
import com.ecommerce.entity.Inventory;
import com.ecommerce.entity.Product;
import com.ecommerce.entity.User;
import com.ecommerce.repository.InventoryRepository;
import com.ecommerce.repository.ProductRepository;
import com.ecommerce.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    private final ProductRepository productRepository;
    private final InventoryRepository inventoryRepository;
    private final UserRepository userRepository;

    // This constructor receives the repositories needed by the product service.
    public ProductService(ProductRepository productRepository, InventoryRepository inventoryRepository, UserRepository userRepository) {
        this.productRepository = productRepository;
        this.inventoryRepository = inventoryRepository;
        this.userRepository = userRepository;
    }

    // This method gets the public product list and can filter by category.
    public List<ProductResponse> getAllProducts(String category) {
        List<Product> productList;

        if (category == null || category.isBlank()) {
            productList = productRepository.findByIsActiveTrueOrderByIdDesc();
        } else {
            productList = productRepository.findByCategoryIgnoreCaseAndIsActiveTrueOrderByIdDesc(category.trim());
        }

        return buildProductResponseList(productList);
    }

    // This method gets only the products that belong to the logged-in seller.
    public List<ProductResponse> getProductsForSeller(String sellerEmail) {
        User foundSeller = findUserByEmail(sellerEmail);
        List<Product> productList = productRepository.findBySellerIdOrderByIdDesc(foundSeller.getId());
        return buildProductResponseList(productList);
    }

    // This method creates a new product for the logged-in seller.
    public ProductResponse createProduct(Product product, String sellerEmail) {
        User foundSeller = findUserByEmail(sellerEmail);
        int openingStock = getOpeningStock(product);

        product.setId(null);
        product.setSellerId(foundSeller.getId());
        product.setIsActive(true);

        Product savedProduct = productRepository.save(product);

        Inventory newInventory = new Inventory();
        newInventory.setProductId(savedProduct.getId());
        newInventory.setQuantity(openingStock);
        newInventory.setUpdatedBy(foundSeller.getId());
        inventoryRepository.save(newInventory);

        return buildProductResponse(savedProduct, foundSeller, openingStock);
    }

    // This method updates a product for the logged-in seller.
    public ProductResponse updateProduct(Long productId, Product product, String sellerEmail) {
        User foundSeller = findUserByEmail(sellerEmail);
        Optional<Product> foundProduct = productRepository.findById(productId);

        if (foundProduct.isEmpty()) {
            throw new RuntimeException("Product not found");
        }

        Product savedProduct = foundProduct.get();
        validateProductOwner(savedProduct, foundSeller);

        savedProduct.setName(product.getName());
        savedProduct.setCategory(product.getCategory());
        savedProduct.setDescription(product.getDescription());
        savedProduct.setPrice(product.getPrice());
        savedProduct.setImageUrl(product.getImageUrl());

        Product updatedProduct = productRepository.save(savedProduct);

        if (product.getStock() != null && product.getStock() >= 0) {
            Optional<Inventory> optInventory = inventoryRepository.findById(updatedProduct.getId());
            if (optInventory.isPresent()) {
                Inventory inv = optInventory.get();
                inv.setQuantity(product.getStock());
                inv.setUpdatedBy(foundSeller.getId());
                inventoryRepository.save(inv);
            }
        }

        int currentStock = findStockByProductId(updatedProduct.getId());
        return buildProductResponse(updatedProduct, foundSeller, currentStock);
    }

    // This method deletes a product if it belongs to the logged-in seller.
    public void deleteProduct(Long productId, String sellerEmail) {
        User foundSeller = findUserByEmail(sellerEmail);
        Optional<Product> foundProduct = productRepository.findById(productId);

        if (foundProduct.isEmpty()) {
            throw new RuntimeException("Product not found");
        }

        Product savedProduct = foundProduct.get();
        validateProductOwner(savedProduct, foundSeller);

        productRepository.deleteById(productId);

        Optional<Inventory> foundInventory = inventoryRepository.findById(productId);
        if (foundInventory.isPresent()) {
            inventoryRepository.deleteById(productId);
        }
    }

    // This method converts many Product objects into ProductResponse objects.
    private List<ProductResponse> buildProductResponseList(List<Product> productList) {
        List<ProductResponse> responseList = new ArrayList<>();

        for (int index = 0; index < productList.size(); index++) {
            Product currentProduct = productList.get(index);
            User foundSeller = findSellerById(currentProduct.getSellerId());
            int currentStock = findStockByProductId(currentProduct.getId());
            ProductResponse currentResponse = buildProductResponse(currentProduct, foundSeller, currentStock);
            responseList.add(currentResponse);
        }

        return responseList;
    }

    // This method creates one ProductResponse object from a Product object.
    private ProductResponse buildProductResponse(Product product, User seller, int stock) {
        ProductResponse response = new ProductResponse();
        response.setId(product.getId());
        response.setName(product.getName());
        response.setDescription(product.getDescription());
        response.setPrice(product.getPrice());
        response.setCategory(product.getCategory());
        response.setSellerId(product.getSellerId());
        response.setIsActive(product.getIsActive());
        response.setImageUrl(product.getImageUrl());
        response.setStock(stock);

        if (seller != null) {
            response.setSellerName(seller.getName());
            response.setSellerEmail(seller.getEmail());
            response.setSellerPhone(seller.getPhone());
        }

        return response;
    }

    // This method gets the seller row that matches the given email.
    private User findUserByEmail(String email) {
        Optional<User> foundUser = userRepository.findByEmail(email);

        if (foundUser.isEmpty()) {
            throw new RuntimeException("User not found");
        }

        return foundUser.get();
    }

    // This method gets the seller row that matches the given id.
    private User findSellerById(Long sellerId) {
        if (sellerId == null) {
            return null;
        }

        Optional<User> foundSeller = userRepository.findById(sellerId);
        if (foundSeller.isEmpty()) {
            return null;
        }

        return foundSeller.get();
    }

    // This method gets the stock value for a product from the inventory table.
    private int findStockByProductId(Long productId) {
        Optional<Inventory> foundInventory = inventoryRepository.findById(productId);

        if (foundInventory.isEmpty()) {
            return 0;
        }

        return foundInventory.get().getQuantity();
    }

    // This method makes sure the opening stock is never negative.
    private int getOpeningStock(Product product) {
        if (product.getStock() == null) {
            return 0;
        }

        if (product.getStock() < 0) {
            return 0;
        }

        return product.getStock();
    }

    // This method checks whether the current user can manage the product.
    private void validateProductOwner(Product product, User foundSeller) {
        boolean isAdmin = "INVENTORY_ADMIN".equals(foundSeller.getRole());
        boolean isOwner = foundSeller.getId().equals(product.getSellerId());

        if (!isAdmin && !isOwner) {
            throw new RuntimeException("You can manage only your own products");
        }
    }
}
