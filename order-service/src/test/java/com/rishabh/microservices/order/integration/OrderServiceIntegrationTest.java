package com.rishabh.microservices.order.integration;

import com.rishabh.microservices.order.OrderServiceApplication;
import com.rishabh.microservices.order.application.OrderApplicationService;
import com.rishabh.microservices.order.domain.OrderEntity;
import com.rishabh.microservices.order.domain.OrderRepository;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;
import com.rishabh.microservices.order.domain.OutboxRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest(classes = OrderServiceApplication.class)
class OrderServiceIntegrationTest {
    @Autowired OrderApplicationService service;
    @Autowired OrderRepository orders;
    @Autowired OutboxRepository outbox;
    @Autowired ObjectMapper objectMapper;

    @BeforeEach
    void clearDatabase() {
        outbox.deleteAll();
        orders.deleteAll();
    }

    @Test
    void oneTransactionStoresOrderAndPublicationIntent() {
        OrderEntity created = service.create("key-1", "BOOK-1", 2, new BigDecimal("20.00"));

        assertEquals(1L, orders.count());
        assertEquals(1L, outbox.count());
        assertEquals(1L, outbox.countByPublishedFalse());
        assertEquals(OrderEntity.Status.PENDING, created.getStatus());
    }

    @Test
    void outboxPayloadUsesRealJsonEscapingForContractValues() throws Exception {
        service.create("key-json", "BOOK-\"SPECIAL", 1, new BigDecimal("10.00"));

        JsonNode payload = objectMapper.readTree(outbox.findAll().get(0).getPayload());

        assertEquals("BOOK-\"SPECIAL", payload.get("sku").asText());
        assertEquals(1, payload.get("schemaVersion").asInt());
    }

    @Test
    void duplicateIdempotencyKeyReturnsOriginalOrderWithoutNewOutboxRow() {
        OrderEntity first = service.create("key-1", "BOOK-1", 2, new BigDecimal("20.00"));
        OrderEntity retry = service.create("key-1", "BOOK-1", 2, new BigDecimal("20.00"));

        assertEquals(first.getId(), retry.getId());
        assertEquals(1L, orders.count());
        assertEquals(1L, outbox.count());
    }
}
