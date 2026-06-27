package com.rum.orderservice.service.impl;

import com.rum.orderservice.dto.OrderLineItemRequestDTO;
import com.rum.orderservice.dto.OrderRequestDTO;
import com.rum.orderservice.dto.OrderResponseDTO;
import com.rum.orderservice.mapper.OrderMapper;
import com.rum.orderservice.model.OrderEntity;
import com.rum.orderservice.repository.OrderRepository;
import com.rum.orderservice.service.OrderService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@AllArgsConstructor
public class OrderServiceImpl implements OrderService {

    private OrderMapper orderMapper;
    private OrderRepository orderRepository;

    @Override
    public OrderResponseDTO placeOrder(OrderRequestDTO orderRequest) {
        OrderEntity order = orderMapper.mapToEntity(orderRequest);
        order.setOrderNumber(UUID.randomUUID());
        OrderEntity saved = orderRepository.save(order);
        return orderMapper.mapToResponse(saved);
    }
}
