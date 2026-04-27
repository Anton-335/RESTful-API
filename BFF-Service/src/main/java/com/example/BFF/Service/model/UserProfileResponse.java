package com.example.BFF.Service.model;

import java.util.List;


public record UserProfileResponse(UserDto user, List<OrderDto> orders) {}