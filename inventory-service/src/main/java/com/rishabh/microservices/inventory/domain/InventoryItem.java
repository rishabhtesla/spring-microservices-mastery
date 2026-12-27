package com.rishabh.microservices.inventory.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Version;

/** Inventory aggregate owned exclusively by inventory service. */
@Entity
@Table(name = "inventory_item")
public class InventoryItem {
    @Id
    @Column(length = 60)
    private String sku;

    @Column(nullable = false)
    private int availableUnits;

    @Version
    private long version;

    protected InventoryItem() { }

    public static InventoryItem create(String sku, int availableUnits) {
        if (sku == null || sku.isBlank() || availableUnits < 0) {
            throw new IllegalArgumentException("sku is required and units must not be negative");
        }
        InventoryItem item = new InventoryItem();
        item.sku = sku.trim();
        item.availableUnits = availableUnits;
        return item;
    }

    /** Atomically changes this entity inside the caller's database transaction. */
    public boolean reserve(int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("quantity must be positive");
        }
        if (availableUnits < quantity) {
            return false;
        }
        availableUnits -= quantity;
        return true;
    }

    public String getSku() { return sku; }
    public int getAvailableUnits() { return availableUnits; }
}
