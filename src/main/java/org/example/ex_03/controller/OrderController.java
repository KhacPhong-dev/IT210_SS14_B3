package org.example.ex_03.controller;

import org.example.ex_03.service.OrderService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/order")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping("/buy")
    public String buy(@RequestParam Long productId, @RequestParam Long userId) {
        return orderService.purchase(productId, userId);
    }
}
