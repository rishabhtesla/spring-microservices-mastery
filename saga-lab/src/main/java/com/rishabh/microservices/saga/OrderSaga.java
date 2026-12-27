package com.rishabh.microservices.saga;

import java.math.BigDecimal;
import java.util.Objects;

/**
 * Explicit orchestration policy. Each remote step commits independently, so a
 * later rejection requires a compensating action rather than database rollback.
 */
public final class OrderSaga {
    private final InventoryPort inventory;
    private final PaymentPort payment;
    private final OrderStatusPort orders;

    public OrderSaga(InventoryPort inventory, PaymentPort payment, OrderStatusPort orders) {
        this.inventory = Objects.requireNonNull(inventory);
        this.payment = Objects.requireNonNull(payment);
        this.orders = Objects.requireNonNull(orders);
    }

    public Outcome execute(long orderId, String sku, int quantity, BigDecimal total) {
        if (!inventory.reserve(orderId, sku, quantity)) {
            orders.reject(orderId, "inventory unavailable");
            return Outcome.REJECTED_INVENTORY;
        }

        try {
            if (!payment.charge(orderId, total)) {
                // Reservation already committed remotely. Release is a new action,
                // not a rollback of the original inventory transaction.
                inventory.release(orderId, sku, quantity);
                orders.reject(orderId, "payment declined");
                return Outcome.REJECTED_PAYMENT;
            }
            orders.confirm(orderId);
            return Outcome.CONFIRMED;
        } catch (RuntimeException ambiguousFailure) {
            // A timeout may mean payment failed or succeeded without a response.
            // Blind compensation could release goods after a successful charge.
            return Outcome.REQUIRES_RECONCILIATION;
        }
    }

    public enum Outcome {
        CONFIRMED,
        REJECTED_INVENTORY,
        REJECTED_PAYMENT,
        REQUIRES_RECONCILIATION
    }
}
