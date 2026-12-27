package com.rishabh.microservices.order.application;

import com.rishabh.microservices.order.domain.OrderEntity;
import com.rishabh.microservices.order.domain.OrderRepository;
import com.rishabh.microservices.order.domain.OutboxEvent;
import com.rishabh.microservices.order.domain.OutboxRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.Objects;

/** Owns order creation, idempotency lookup, and atomic order/outbox persistence. */
@Service
public class OrderApplicationService {
    private final OrderRepository orders;
    private final OutboxRepository outbox;

    public OrderApplicationService(OrderRepository orders, OutboxRepository outbox) {
        this.orders = Objects.requireNonNull(orders);
        this.outbox = Objects.requireNonNull(outbox);
    }

    @Transactional
    public OrderEntity create(String idempotencyKey, String sku, int quantity, BigDecimal total) {
        if (idempotencyKey == null || idempotencyKey.isBlank()) {
            throw new IllegalArgumentException("Idempotency-Key header is required");
        }
        // Returning the original order makes a client retry safe after it lost the
        // first HTTP response. The database unique constraint handles race safety.
        return orders.findByIdempotencyKey(idempotencyKey).orElseGet(() -> {
            OrderEntity saved = orders.save(OrderEntity.create(idempotencyKey, sku, quantity, total));
            outbox.save(OutboxEvent.orderCreated(saved));
            return saved;
        });
    }
}
