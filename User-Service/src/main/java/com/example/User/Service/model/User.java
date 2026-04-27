package com.example.User.Service.model;

public record User(
        String id,
        String fullName,
        String deliveryAddress,
        String phone,
        String email
) {}