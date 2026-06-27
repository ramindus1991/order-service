package com.rum.orderservice.dto;

import java.util.List;

public record OrderRequestDTO (List<OrderLineItemRequestDTO> orderLineItems){}
