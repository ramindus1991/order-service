package com.rum.orderservice.model;

import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import lombok.Data;

import java.util.List;
import java.util.UUID;

@Entity
@Data
public class OrderEntity extends BaseEntity {

    private UUID orderNumber;
    @OneToMany
    private List<OrderLineItemEntity> orderLineItems;
}
