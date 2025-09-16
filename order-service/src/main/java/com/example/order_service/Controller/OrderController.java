package com.example.order_service.Controller;

import com.example.order_service.DTO.OrderResponse;
import com.example.order_service.Model.OrderEntity;
import com.example.order_service.Service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/orders")
public class OrderController {
    @Autowired
    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping
    public OrderEntity createOrder(@RequestBody OrderEntity order)
    {
        return orderService.createOrder(order);
    }

    @GetMapping("/{id}")
    public Mono<OrderResponse> getOrder(@PathVariable Long id)
    {
        return orderService.getOrderWithUser(id);
    }
}
