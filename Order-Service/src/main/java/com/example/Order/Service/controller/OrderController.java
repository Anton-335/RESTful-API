package com.example.Order.Service.controller;

import com.example.Order.Service.model.Order;
import com.example.Order.Service.model.OrderItem;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private static final Map<String, List<Order>> ORDER_DB = Map.of(
            "1", List.of(
                    new Order("ORD-100", "1", 1500.0, "RUB", List.of(
                            new OrderItem("ITEM-1", "Книга 'Чистый код'", 2, 750.0)
                    )),
                    new Order("ORD-101", "1", 320.0, "RUB", List.of(
                            new OrderItem("ITEM-2", "Кофе зерновой", 1, 320.0)
                    ))
            ),
            "2", List.of(
                    new Order("ORD-200", "2", 5400.0, "RUB", List.of(
                            new OrderItem("ITEM-3", "Ноутбук", 1, 5400.0)
                    ))
            )
    );
    @GetMapping("/by-user/{user}")
    public List<Order> getOrdersByUser(@PathVariable String user) {
        return ORDER_DB.getOrDefault(user, List.of());
    }
}