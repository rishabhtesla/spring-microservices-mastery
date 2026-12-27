package com.rishabh.microservices.order.domain;

import tools.jackson.core.JacksonException;
import tools.jackson.databind.json.JsonMapper;
import com.rishabh.microservices.contracts.OrderCreatedEvent;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.Instant;
import java.util.UUID;

/**
 * Publication intent written in the same transaction as the order. Operational
 * durability depends on using a persistent database; the learning H2 profile is disposable.
 */
@Entity
@Table(name = "outbox_event")
public class OutboxEvent {
    @Id
    @Column(length = 36)
    private String id;

    @Column(nullable = false)
    private Long aggregateId;

    @Column(nullable = false, length = 80)
    private String eventType;

    @Column(nullable = false, length = 2_000)
    private String payload;

    @Column(nullable = false)
    private Instant createdAt;

    @Column(nullable = false)
    private boolean published;

    protected OutboxEvent() { }

    public static OutboxEvent orderCreated(OrderEntity order) {
        OutboxEvent event = new OutboxEvent();
        event.id = UUID.randomUUID().toString();
        event.aggregateId = order.getId();
        event.eventType = "OrderCreated.v1";
        event.createdAt = Instant.now();
        OrderCreatedEvent contract = new OrderCreatedEvent(
                event.id,
                order.getId(),
                order.getSku(),
                order.getQuantity(),
                order.getTotal(),
                event.createdAt,
                1);
        try {
            // A real JSON serializer escapes quotes, backslashes, and control
            // characters that would corrupt hand-built JSON payloads.
            event.payload = JsonMapper.builder().findAndAddModules().build()
                    .writeValueAsString(contract);
        } catch (JacksonException exception) {
            throw new IllegalStateException("could not serialize OrderCreated.v1", exception);
        }
        return event;
    }

    public String getId() { return id; }
    public Long getAggregateId() { return aggregateId; }
    public String getEventType() { return eventType; }
    public String getPayload() { return payload; }
    public boolean isPublished() { return published; }
}
