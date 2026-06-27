package com.rum.orderservice.mapper;

import com.rum.orderservice.dto.OrderRequestDTO;
import com.rum.orderservice.dto.OrderResponseDTO;
import com.rum.orderservice.mapper.base.BaseRequestResponseMapper;
import com.rum.orderservice.model.OrderEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface OrderMapper extends BaseRequestResponseMapper<OrderEntity, OrderRequestDTO, OrderResponseDTO> {

}
