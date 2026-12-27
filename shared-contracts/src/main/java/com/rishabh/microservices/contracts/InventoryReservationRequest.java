package com.rishabh.microservices.contracts;

/** HTTP contract used by the synchronous service-call chapter. */
public record InventoryReservationRequest(String requestId, String sku, int quantity) {
    public InventoryReservationRequest {
        if (requestId == null || requestId.isBlank() || sku == null || sku.isBlank() || quantity <= 0) {
            throw new IllegalArgumentException("requestId and sku are required; quantity must be positive");
        }
    }
}
