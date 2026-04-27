package com.example.BFF.Service.model;

import java.util.List;

public record OrderDto(String id, String userId, double amount, String currency, List<OrderItemDto> items) {}
