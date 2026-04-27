package com.example.Order.Service.model;

import java.util.List;

public record Order(
        String id,
        String userId,
        double amount,
        String currency,
        List<OrderItem> items
) {}