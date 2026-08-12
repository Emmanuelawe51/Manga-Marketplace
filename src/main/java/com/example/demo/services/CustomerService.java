package com.example.demo.services;

import com.example.demo.models.Customer;
import com.example.demo.repositories.CustomerRepository;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.HashMap;
import java.util.Optional;
import java.util.Map;

@Service
public class CustomerService {

    @Autowired
    private CustomerRepository customerRepository;

    public boolean register(String username, String password) {
        if (customerRepository.findByUsername(username).isPresent()) {
            return false; 
        }
        Customer customer = new Customer(username, password);
        customerRepository.save(customer);
        return true;
    }

    public Customer login(String username, String password) {
        Optional<Customer> customer = customerRepository.findByUsername(username);
        if (customer.isPresent() && customer.get().getPassword().equals(password)) {
            return customer.get();
        }
        return null;
    }
    public void save(Customer customer) {
        customerRepository.save(customer);
    }
}
