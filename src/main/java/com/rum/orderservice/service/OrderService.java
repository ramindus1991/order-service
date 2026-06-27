package com.rum.orderservice.service;

import com.rum.orderservice.dto.OrderRequestDTO;
import com.rum.orderservice.dto.OrderResponseDTO;

public interface OrderService {

    OrderResponseDTO placeOrder(OrderRequestDTO orderRequest);

}
