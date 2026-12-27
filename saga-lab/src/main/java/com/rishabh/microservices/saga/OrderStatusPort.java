package com.rishabh.microservices.saga;

/** Order-service commands used after distributed steps resolve. */
public interface OrderStatusPort {
    void confirm(long orderId);

    void reject(long orderId, String reason);
}
