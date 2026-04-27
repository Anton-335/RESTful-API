package com.example.BFF.Service.service;

import com.example.BFF.Service.model.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BffService {

    private final WebClient userClient;
    private final WebClient orderClient;

    public Mono<UserProfileResponse> aggregateUserProfile(String userId) {

        Mono<UserDto> userMono = userClient.get()
                .uri("/{id}", userId)
                .retrieve()
                .bodyToMono(UserDto.class);

        Mono<List<OrderDto>> ordersMono = orderClient.get()
                .uri("/by-user/{user}", userId)
                .retrieve()
                .bodyToFlux(OrderDto.class)
                .collectList();


        return Mono.zip(userMono, ordersMono, UserProfileResponse::new);
    }
}