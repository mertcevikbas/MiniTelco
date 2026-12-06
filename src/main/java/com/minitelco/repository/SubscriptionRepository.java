/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.minitelco.repository;

import com.minitelco.model.Subscription;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface SubscriptionRepository
        extends JpaRepository<Subscription, Long> {


    List<Subscription> findByCustomer_Id(
            Long customerId
    );


    boolean existsByCustomer_IdAndActiveTrue(
            Long customerId
    );
}