/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.minitelco.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "plans")
public class Plan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private Double monthlyPrice;
    private Integer internetGb;
    private Integer minuteLimit;

    public Plan() {
    }

    public Plan(
            String name,
            Double monthlyPrice,
            Integer internetGb,
            Integer minuteLimit
    ) {
        this.name = name;
        this.monthlyPrice = monthlyPrice;
        this.internetGb = internetGb;
        this.minuteLimit = minuteLimit;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Double getMonthlyPrice() {
        return monthlyPrice;
    }

    public void setMonthlyPrice(Double monthlyPrice) {
        this.monthlyPrice = monthlyPrice;
    }

    public Integer getInternetGb() {
        return internetGb;
    }

    public void setInternetGb(Integer internetGb) {
        this.internetGb = internetGb;
    }

    public Integer getMinuteLimit() {
        return minuteLimit;
    }

    public void setMinuteLimit(Integer minuteLimit) {
        this.minuteLimit = minuteLimit;
    }
}