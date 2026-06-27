package com.rum.orderservice.model;

import jakarta.persistence.Entity;
import lombok.Data;

import java.math.BigDecimal;

@Entity
@Data
public class OrderLineItemEntity extends BaseEntity {

    private String skuCode;
    private BigDecimal price;
    private BigDecimal quantity;

}
