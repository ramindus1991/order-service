package com.rum.orderservice.controller;

import com.rum.orderservice.dto.OrderRequestDTO;
import com.rum.orderservice.dto.OrderResponseDTO;
import com.rum.orderservice.service.OrderService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/order")
@AllArgsConstructor
public class OrderController {

    private OrderService orderService;

    @PostMapping
    public OrderResponseDTO placeOrder(@RequestBody OrderRequestDTO orderRequest){
        return orderService.placeOrder(orderRequest);
    }
}
