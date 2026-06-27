package com.rum.orderservice.dto;

import java.math.BigDecimal;

public record OrderLineItemRequestDTO(String skuCode, BigDecimal price, BigDecimal quantity) {}
