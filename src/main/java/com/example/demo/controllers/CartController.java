package com.example.demo.controllers;

import com.example.demo.services.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.http.ResponseEntity;
import java.util.Map;
import java.util.HashMap;
import java.util.stream.Collectors;


@Controller
public class CartController {
    @Autowired
    private CartService cartService;

    @GetMapping("/cart")
    public String showCart(Model model) {
        model.addAttribute("cart", cartService.getCart());
        model.addAttribute("totalPrice", cartService.getTotalPrice());
        model.addAttribute("totalQuantity", cartService.getTotalQuantity());
        return "cart";
    }

    @PostMapping("/cart/add/{productName}")
    public String addToCart(@PathVariable String productName) {
        cartService.addToCart(productName);
        return "redirect:/cart";
    }

    @PostMapping("/cart/remove/{productName}")
    @ResponseBody
    public ResponseEntity<String> removeFromCart(@PathVariable String productName) {
        cartService.removeFromCart(productName);
        return ResponseEntity.ok("Product removed successfully");
    }

    @PostMapping("/cart/update/{productName}")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> updateQuantity(@PathVariable String productName, @RequestParam int delta) {
        cartService.updateQuantity(productName, delta);

        Map<String, Object> response = new HashMap<>();
        response.put("totalQuantity", cartService.getTotalQuantity());
        response.put("totalPrice", cartService.getTotalPrice());
        response.put("cartItems", cartService.getCart().getProducts().stream()
                .map(p -> Map.of("name", p.getName(), "quantity", p.getQuantity(), "price", p.getPrice()))
                .collect(Collectors.toList()));

        return ResponseEntity.ok(response);
    }

}
