package com.example.product.repository;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import com.example.product.Product;

/**
 * TODO: Implement an in-memory repository containing at least seven products.
 * Include several categories and both available and unavailable products.
 *
 * After completing product.proto, import the generated Product message and
 * implement the methods below.
 */
public class ProductRepository {

    // TODO: Store products in an appropriate collection.
    private final Map<Integer, Product> products = new LinkedHashMap<>();

    public ProductRepository() {
    add(100, "Laptop", "15 inch, 16GB RAM", 25000, true, "Electronics", 4.5f);
    add(101, "RTX 3060", "Graphics card", 12000, false, "Electronics", 4.7f);
    add(102, "Clean Code", "Robert C. Martin", 450, true, "Books", 4.8f);
    add(103, "Effective Java", "Joshua Bloch", 520, false, "Books", 4.9f);
    add(104, "Desk Lamp", "LED desk lamp", 300, true, "Home", 4.1f);
    add(105, "Coffee Mug", "Ceramic mug", 120, true, "Home", 3.9f);
    add(106, "Gaming Mouse", "Mouse with macros", 750, true, "Accessories", 4.4f);
}

private void add(int productId, String name, String description, double price,
                 boolean available, String category, float rating) {
    products.put(productId, Product.newBuilder()
            .setProductId(productId)
            .setName(name)
            .setDescription(description)
            .setPrice(price)
            .setAvailable(available)
            .setCategory(category)
            .setRating(rating)
            .build());
}

    public Optional<com.example.product.Product> findById(int productId) {
        // TODO: Find and return a product by its ID.
        return Optional.ofNullable(products.get(productId));
    }

    public List<com.example.product.Product> findAll() {
        // TODO: Return all products.
        return List.copyOf(products.values());
    }

    public List<com.example.product.Product> findAvailable() {
        // TODO: Return only products whose available field is true.
        return products.values().stream().filter(Product::getAvailable).toList();
    }
}
