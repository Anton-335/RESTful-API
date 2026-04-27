package com.example.BFF.Service.controller;

import com.example.BFF.Service.model.UserProfileResponse;
import com.example.BFF.Service.service.BffService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/site-bff/user")
@RequiredArgsConstructor
public class BffController {

    private final BffService bffService;

    @GetMapping("/{userId}")
    public Mono<UserProfileResponse> getUserProfile(@PathVariable String userId) {
        return bffService.aggregateUserProfile(userId);
    }
}