package com.rishabh.microservices.contracts;

/** Stable reservation result returned for both first and duplicate requests. */
public record InventoryReservationResponse(String requestId, String status, int remainingUnits) {
}
