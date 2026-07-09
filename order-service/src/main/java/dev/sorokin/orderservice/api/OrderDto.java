package dev.sorokin.orderservice.api;

import dev.sorokin.orderservice.domain.OrderItemEntity;
import dev.sorokin.orderservice.domain.OrderStatus;

import java.math.BigDecimal;
import java.util.Set;

public record OrderDto(
        Long id,
        Long customerId,
        String address,
        BigDecimal totalAmount,
        String courierName,
        Integer etaMinutes,
        OrderStatus orderStatus,
        Set<OrderItemEntity> orderItemEntities
) {
}
