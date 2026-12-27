package com.rishabh.microservices.saga;

/** Remote inventory capability required by the saga policy. */
public interface InventoryPort {
    boolean reserve(long orderId, String sku, int quantity);

    void release(long orderId, String sku, int quantity);
}
