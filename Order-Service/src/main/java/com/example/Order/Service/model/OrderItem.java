package com.example.Order.Service.model;

public record OrderItem(
        String id,
        String name,
        int quantity,
        double price
) {}