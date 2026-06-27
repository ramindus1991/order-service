package com.rum.orderservice.dto;

import java.util.List;
import java.util.UUID;

public record OrderResponseDTO(Long id, UUID orderNumber, List<OrderLineItemResponseDTO> orderLineItems){}
