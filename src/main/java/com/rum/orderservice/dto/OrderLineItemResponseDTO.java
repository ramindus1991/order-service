package com.rum.orderservice.dto;

import java.math.BigDecimal;

public record OrderLineItemResponseDTO(Long id, String skuCode, BigDecimal price, BigDecimal quantity) {}
