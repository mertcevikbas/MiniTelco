/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.minitelco.controller;

import com.minitelco.model.Plan;
import com.minitelco.repository.PlanRepository;

import java.util.List;

import org.springframework.http.ResponseEntity;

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
@RequestMapping("/api/plans")
public class PlanController {

    private final PlanRepository planRepository;

    public PlanController(
            PlanRepository planRepository
    ) {
        this.planRepository = planRepository;
    }

    // Bütün tarifeleri getirir
    @GetMapping
    public List<Plan> getAllPlans() {
        return planRepository.findAll();
    }

    // ID değerine göre tek bir tarifeyi getirir
    @GetMapping("/{id}")
    public ResponseEntity<Plan> getPlanById(
            @PathVariable Long id
    ) {
        return planRepository
                .findById(id)
                .map(ResponseEntity::ok)
                .orElse(
                    ResponseEntity
                        .notFound()
                        .build()
                );
    }

    // Yeni tarife oluşturur
    @PostMapping
    public Plan addPlan(
            @RequestBody Plan plan
    ) {
        return planRepository.save(plan);
    }

    // Mevcut tarifeyi günceller
    @PutMapping("/{id}")
    public ResponseEntity<Plan> updatePlan(
            @PathVariable Long id,
            @RequestBody Plan updatedPlan
    ) {
        Plan plan = planRepository
                .findById(id)
                .orElse(null);

        if (plan == null) {
            return ResponseEntity
                    .notFound()
                    .build();
        }

        plan.setName(
                updatedPlan.getName()
        );

        plan.setMonthlyPrice(
                updatedPlan.getMonthlyPrice()
        );

        plan.setInternetGb(
                updatedPlan.getInternetGb()
        );

        plan.setMinuteLimit(
                updatedPlan.getMinuteLimit()
        );

        Plan savedPlan =
                planRepository.save(plan);

        return ResponseEntity.ok(savedPlan);
    }

    // Tarifeyi siler
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePlan(
            @PathVariable Long id
    ) {
        if (!planRepository.existsById(id)) {
            return ResponseEntity
                    .notFound()
                    .build();
        }

        planRepository.deleteById(id);

        return ResponseEntity
                .noContent()
                .build();
    }
}