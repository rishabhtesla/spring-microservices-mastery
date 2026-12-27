package com.rishabh.microservices.order.web;

import com.rishabh.microservices.order.domain.OrderEntity;

import java.math.BigDecimal;

public record OrderResponse(Long id, String sku, int quantity, BigDecimal total, String status) {
    public static OrderResponse from(OrderEntity order) {
        return new OrderResponse(order.getId(), order.getSku(), order.getQuantity(),
                order.getTotal(), order.getStatus().name());
    }
}
