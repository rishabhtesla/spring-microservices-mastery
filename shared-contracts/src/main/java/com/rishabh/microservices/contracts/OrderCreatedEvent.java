package com.rishabh.microservices.contracts;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.Objects;

/** Version-one integration event; changing its fields requires compatibility planning. */
public record OrderCreatedEvent(
        String eventId,
        long orderId,
        String sku,
        int quantity,
        BigDecimal total,
        Instant occurredAt,
        int schemaVersion) {
    public OrderCreatedEvent {
        Objects.requireNonNull(eventId);
        Objects.requireNonNull(sku);
        Objects.requireNonNull(total);
        Objects.requireNonNull(occurredAt);
        if (quantity <= 0 || schemaVersion != 1) {
            throw new IllegalArgumentException("quantity must be positive and schemaVersion must be 1");
        }
    }
}
