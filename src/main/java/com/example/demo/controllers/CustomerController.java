package com.example.demo.controllers;

import com.example.demo.models.Customer;
import com.example.demo.models.Cart;
import com.example.demo.models.CustomerOrder; 
import com.example.demo.services.CartService;
import com.example.demo.models.Product;
import com.example.demo.services.CustomerService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.ArrayList;

@Controller
public class CustomerController {
    @Autowired
    private CustomerService customerService;

    @Autowired
    private CartService cartService;

    @GetMapping("/login")
    public String showLoginPage() {
        return "login";
    }

    @PostMapping("/login")
    public String login(@RequestParam String username, @RequestParam String password, HttpSession session) {
        if (customerService.login(username, password) != null) {
            session.setAttribute("customer", customerService.login(username, password));
            return "redirect:/products";
        }
        return "redirect:/login?error=true";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }

    @GetMapping("/signup")
    public String showSignUpPage() {
        return "signup";
    }

    @PostMapping("/signup")
    public String signUp(@RequestParam String username, @RequestParam String password, Model model) {
        if (!customerService.register(username, password)) {
            model.addAttribute("error", "Username already taken");
            return "signup";
        }
        return "redirect:/login";
    }

    @GetMapping("/account")
    public String showAccountPage(HttpSession session, Model model) {
        if (session.getAttribute("customer") == null) {
            return "redirect:/login";
        }
        model.addAttribute("customer", session.getAttribute("customer"));
        return "profile";
    }

    @PostMapping("/cart/purchase")
    public String purchase(HttpSession session, Model model) {

        Customer customer = (Customer) session.getAttribute("customer");
        if (customer == null) {
            return "redirect:/login";
        }

        // Retrieve the cart
        Cart cart = cartService.getCart();
        if (cart.getProducts().isEmpty()) {
            model.addAttribute("error", "Your cart is empty.");
            return "cart";
        }

        // Create a new order
        CustomerOrder order = new CustomerOrder();
        order.setOrderDate(LocalDateTime.now());
        order.setTotalPrice(cartService.getTotalPrice()); 

        // Add items from the cart to the order
        for (Product product : cart.getProducts()) {
            order.getItems().add(product); 
        }

        // Link the order to the customer
        order.setCustomer(customer);

        // Add the order to the customer's order history
        customer.getOrderHistory().add(order);

        // Save the updated customer
        customerService.save(customer);

        // Update the session with the modified customer
        session.setAttribute("customer", customer);

        System.out.println("Cart before purchase: " + cart.getProducts());
        cartService.clearCart();
        System.out.println("Cart after purchase: " + cart.getProducts());


        return "redirect:/account";
    }

    public void save(Customer customer) {
        customerService.save(customer);
    }
}
