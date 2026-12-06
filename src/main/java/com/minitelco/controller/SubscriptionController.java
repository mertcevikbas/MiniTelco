/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.minitelco.controller;

import com.minitelco.dto.SubscriptionRequest;
import com.minitelco.model.Customer;
import com.minitelco.model.Plan;
import com.minitelco.model.Subscription;
import com.minitelco.repository.CustomerRepository;
import com.minitelco.repository.PlanRepository;
import com.minitelco.repository.SubscriptionRepository;
import java.time.LocalDate;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/api/subscriptions")
public class SubscriptionController {

    private final SubscriptionRepository subscriptionRepository;
    private final CustomerRepository customerRepository;
    private final PlanRepository planRepository;

    public SubscriptionController(
            SubscriptionRepository subscriptionRepository,
            CustomerRepository customerRepository,
            PlanRepository planRepository
    ) {
        this.subscriptionRepository = subscriptionRepository;
        this.customerRepository = customerRepository;
        this.planRepository = planRepository;
    }

    @GetMapping
    public List<Subscription> getAllSubscriptions() {
        return subscriptionRepository.findAll();
    }
    
    @GetMapping("/{id}")
    public Subscription getSubcriptionById(@PathVariable Long id){
        return subscriptionRepository.findById(id).orElse(null);
    }

    @PostMapping
    public Subscription addSubscription(
            @RequestBody SubscriptionRequest request
    ) {
        Customer customer = customerRepository
                .findById(request.getCustomerId())
                .orElse(null);
        Plan plan = planRepository
                .findById(request.getPlanId())
                .orElse(null);
        if (customer == null || plan == null) {
            return null;
        }
        Subscription subscription = new Subscription();
        subscription.setCustomer(customer);
        subscription.setPlan(plan);
        subscription.setStartDate(LocalDate.now());
        subscription.setActive(true);
        return subscriptionRepository.save(subscription);
    }
    
    @PatchMapping("/{id}/cancel")
     public Subscription cancelSubscription(@PathVariable Long id) {

        Subscription subscription = subscriptionRepository
                .findById(id)
                .orElse(null);

        if (subscription == null) {
            return null;
        }

        subscription.setActive(false);
        subscription.setEndDate(LocalDate.now());
        return subscriptionRepository.save(subscription);
    }
}