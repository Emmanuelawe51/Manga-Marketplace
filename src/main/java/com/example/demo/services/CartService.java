package com.example.demo.services;

import com.example.demo.models.Cart;
import com.example.demo.models.Customer;
import com.example.demo.models.Product;
import com.example.demo.repositories.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CartService {
    @Autowired
    private ProductRepository productRepository;

    private Cart cart = new Cart(); // In-memory cart

    public Cart getCart() {
        return cart;
    }

    public void addToCart(String productName) {
        Product product = productRepository.findByName(productName)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        // Check if product is already in the cart
        for (Product p : cart.getProducts()) {
            if (p.getName().equals(product.getName())) {
                p.setQuantity(p.getQuantity() + 1);
                return;
            }
        }

        product.setQuantity(1);
        cart.getProducts().add(product);
    }


    public void removeFromCart(String productName) {
        cart.getProducts().removeIf(p -> p.getName().equals(productName));
    }


    public int getTotalQuantity() {
        return cart.getProducts().stream()
                .mapToInt(Product::getQuantity)
                .sum();
    }

    public double getTotalPrice() {
        return cart.getProducts().stream()
                .mapToDouble(product -> product.getPrice() * product.getQuantity())
                .sum();
    }

    public void updateQuantity(String productName, int delta) {

        Product productToRemove = null;

        for (Product product : cart.getProducts()) {
            if (product.getName().equals(productName)) {
                int newQuantity = product.getQuantity() + delta;

                if (newQuantity > 0) {
                    product.setQuantity(newQuantity); 
                } else {
                    productToRemove = product; 
                }
                break;
            }
        }

        if (productToRemove != null) {
            cart.getProducts().remove(productToRemove);
        }
    }

    public void clearCart() {
        cart.getProducts().clear();
    }
}
