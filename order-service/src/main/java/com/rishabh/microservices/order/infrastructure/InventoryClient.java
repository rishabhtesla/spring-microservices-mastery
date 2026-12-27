package com.rishabh.microservices.order.infrastructure;

import com.rishabh.microservices.contracts.InventoryReservationRequest;
import com.rishabh.microservices.contracts.InventoryReservationResponse;

/** Synchronous downstream port; callers must define timeout and failure policy. */
public interface InventoryClient {
    InventoryReservationResponse reserve(InventoryReservationRequest request);
}
