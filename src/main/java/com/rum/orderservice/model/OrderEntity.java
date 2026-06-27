package com.rum.orderservice.model;

import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import lombok.Data;

import java.util.List;

@Entity
@Data
public class OrderEntity extends BaseEntity {

    private String orderNumber;
    @OneToMany
    private List<OrderLineItemEntity> orderLineItems;
}
