package com.rishabh.microservices.inventory.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/** Stores the result of one idempotent reservation request. */
@Entity
@Table(name = "inventory_reservation")
public class ReservationRecord {
    @Id
    @Column(length = 80)
    private String requestId;

    @Column(nullable = false, length = 60)
    private String sku;

    @Column(nullable = false)
    private int quantity;

    @Column(nullable = false, length = 20)
    private String status;

    @Column(nullable = false)
    private int remainingUnits;

    protected ReservationRecord() { }

    public static ReservationRecord result(String requestId, String sku, int quantity,
                                           String status, int remainingUnits) {
        ReservationRecord record = new ReservationRecord();
        record.requestId = requestId;
        record.sku = sku;
        record.quantity = quantity;
        record.status = status;
        record.remainingUnits = remainingUnits;
        return record;
    }

    public String getRequestId() { return requestId; }
    public String getStatus() { return status; }
    public int getRemainingUnits() { return remainingUnits; }
}
