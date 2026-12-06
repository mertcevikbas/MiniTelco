/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.minitelco.controller;

import com.minitelco.model.Customer;
import com.minitelco.model.Subscription;

import com.minitelco.repository.CustomerRepository;
import com.minitelco.repository.SubscriptionRepository;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.transaction.annotation.Transactional;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    private final CustomerRepository customerRepository;

    private final SubscriptionRepository
            subscriptionRepository;

    public CustomerController(
            CustomerRepository customerRepository,
            SubscriptionRepository subscriptionRepository
    ) {
        this.customerRepository = customerRepository;
        this.subscriptionRepository =
                subscriptionRepository;
    }

  
    @GetMapping
    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }

  
    @GetMapping("/{id}")
    public ResponseEntity<Customer> getCustomerById(
            @PathVariable Long id
    ) {
        return customerRepository
                .findById(id)
                .map(ResponseEntity::ok)
                .orElse(
                    ResponseEntity
                        .notFound()
                        .build()
                );
    }

  
    @PostMapping
    public Customer addCustomer(
            @RequestBody Customer customer
    ) {
        return customerRepository.save(customer);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Customer> updateCustomer(
            @PathVariable Long id,
            @RequestBody Customer updatedCustomer
    ) {
        Customer customer = customerRepository
                .findById(id)
                .orElse(null);

        if (customer == null) {
            return ResponseEntity
                    .notFound()
                    .build();
        }

        customer.setFirstName(
                updatedCustomer.getFirstName()
        );

        customer.setLastName(
                updatedCustomer.getLastName()
        );

        customer.setEmail(
                updatedCustomer.getEmail()
        );

        customer.setPhoneNumber(
                updatedCustomer.getPhoneNumber()
        );

        Customer savedCustomer =
                customerRepository.save(customer);

        return ResponseEntity.ok(savedCustomer);
    }

    @Transactional
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCustomer(
            @PathVariable Long id
    ) {
        if (!customerRepository.existsById(id)) {
            return ResponseEntity
                    .notFound()
                    .build();
        }
        boolean hasActiveSubscription =
                subscriptionRepository
                        .existsByCustomer_IdAndActiveTrue(id);
        if (hasActiveSubscription) {
            return ResponseEntity
                    .status(HttpStatus.CONFLICT)
                    .build();
        }
        List<Subscription> subscriptions =
                subscriptionRepository
                        .findByCustomer_Id(id);

        if (!subscriptions.isEmpty()) {
            subscriptionRepository.deleteAll(
                    subscriptions
            );
 subscriptionRepository.flush();
        }
        customerRepository.deleteById(id);
        return ResponseEntity
                .noContent()
                .build();
    }
}