package com.example.User.Service.controller;

import com.example.User.Service.model.User;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/users")
public class UserController {


    private static final Map<String, User> USER_DB = Map.of(
            "1", new User("1", "Иванов Иван Иванович", "г. Москва, ул. Ленина, 10", "+79001234567", "ivan@test.com"),
            "2", new User("2", "Петрова Анна Сергеевна", "г. Санкт-Петербург, пр. Мира, 5", "+79007654321", "anna@test.com")
    );

    @GetMapping("/{userId}")
    public User getUser(@PathVariable String userId) {
        return USER_DB.get(userId);
    }
}