package com.example.order_service.Service;

import com.example.order_service.DTO.OrderResponse;
import com.example.order_service.DTO.User;
import com.example.order_service.Model.OrderEntity;
import com.example.order_service.Repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Service
public class OrderService {
    @Autowired
    private final OrderRepository orderRepository;

    @Autowired
    private final WebClient webClient;

    public OrderService(OrderRepository orderRepository, WebClient webClient) {
        this.orderRepository = orderRepository;
        this.webClient = webClient;
    }

    public OrderEntity createOrder(OrderEntity order){
        return orderRepository.save(order);
    }

    public Mono<OrderResponse> getOrderWithUser(Long orderId){
        OrderEntity order=orderRepository.findById(orderId)
                .orElseThrow(()->new RuntimeException("Order Not found"));

        Mono<User> userMono=webClient.get()
                .uri("/users/{id}",order.getUserId())
                .retrieve()
                .bodyToMono(User.class);
        return userMono.map(user->new OrderResponse(order.getId(),order.getProductName(),user));
    }
}
//this is the place where we are seeing how microservices share data