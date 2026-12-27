package com.rishabh.microservices.order.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.math.BigDecimal;
import java.time.Instant;

/** Order service owns this data; other services must use APIs/events rather than this table. */
@Entity
@Table(name = "customer_order")
public class OrderEntity {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 80)
    private String idempotencyKey;

    @Column(nullable = false, length = 60)
    private String sku;

    @Column(nullable = false)
    private int quantity;

    @Column(nullable = false, precision = 19, scale = 2)
    private BigDecimal total;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private Status status;

    @Column(nullable = false)
    private Instant createdAt;

    protected OrderEntity() { }

    private OrderEntity(String key, String sku, int quantity, BigDecimal total) {
        if (key == null || key.isBlank() || sku == null || sku.isBlank()) {
            throw new IllegalArgumentException("idempotency key and sku are required");
        }
        if (quantity <= 0 || total == null || total.signum() < 0) {
            throw new IllegalArgumentException("quantity must be positive and total non-negative");
        }
        this.idempotencyKey = key;
        this.sku = sku;
        this.quantity = quantity;
        this.total = total;
        this.status = Status.PENDING;
        this.createdAt = Instant.now();
    }

    public static OrderEntity create(String key, String sku, int quantity, BigDecimal total) {
        return new OrderEntity(key.trim(), sku.trim(), quantity, total);
    }

    public Long getId() { return id; }
    public String getIdempotencyKey() { return idempotencyKey; }
    public String getSku() { return sku; }
    public int getQuantity() { return quantity; }
    public BigDecimal getTotal() { return total; }
    public Status getStatus() { return status; }
    public Instant getCreatedAt() { return createdAt; }

    public enum Status { PENDING, CONFIRMED, REJECTED }
}
