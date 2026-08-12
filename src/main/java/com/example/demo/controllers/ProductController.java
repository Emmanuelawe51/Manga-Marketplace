package com.example.demo.controllers;

import com.example.demo.models.Product;
import com.example.demo.models.Cart;
import com.example.demo.services.CartService;
import com.example.demo.services.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@Controller
public class ProductController {
    @Autowired
    private ProductService productService;
    @Autowired
    private CartService cartService;

    @GetMapping("/products")
    public String showProducts(Model model) {
        List<Product> products = productService.getAllProducts();
        model.addAttribute("products", products);

        // Add the cart object to the model
        Cart cart = cartService.getCart();
        model.addAttribute("cart", cart);

        return "products";
    }

    @GetMapping("/products/{name}")
    public String showProductDetails(@PathVariable String name, Model model) {
        Product product = productService.getProductByName(name);
        model.addAttribute("product", product);

        Cart cart = cartService.getCart();
        model.addAttribute("cart", cart);

        return "product-details";
    }
}
