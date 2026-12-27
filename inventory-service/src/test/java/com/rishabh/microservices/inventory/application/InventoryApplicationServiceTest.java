package com.rishabh.microservices.inventory.application;

import com.rishabh.microservices.contracts.InventoryReservationRequest;
import com.rishabh.microservices.contracts.InventoryReservationResponse;
import com.rishabh.microservices.inventory.InventoryServiceApplication;
import com.rishabh.microservices.inventory.domain.InventoryItem;
import com.rishabh.microservices.inventory.domain.InventoryRepository;
import com.rishabh.microservices.inventory.domain.ReservationRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest(classes = InventoryServiceApplication.class)
class InventoryApplicationServiceTest {
    @Autowired InventoryApplicationService service;
    @Autowired InventoryRepository inventory;
    @Autowired ReservationRepository reservations;

    @BeforeEach
    void resetStock() {
        reservations.deleteAll();
        inventory.deleteAll();
        inventory.save(InventoryItem.create("BOOK-1", 10));
    }

    @Test
    void duplicateRequestConsumesStockExactlyOnceAndReturnsOriginalResult() {
        InventoryReservationRequest request = new InventoryReservationRequest("r-1", "BOOK-1", 3);

        InventoryReservationResponse first = service.reserve(request);
        InventoryReservationResponse retry = service.reserve(request);

        assertEquals("RESERVED", first.status());
        assertEquals(first, retry);
        assertEquals(7, inventory.findById("BOOK-1").orElseThrow().getAvailableUnits());
        assertEquals(1L, reservations.count());
    }

    @Test
    void rejectionIsAlsoPersistedForIdempotentRetry() {
        InventoryReservationRequest request = new InventoryReservationRequest("r-2", "BOOK-1", 99);

        assertEquals("REJECTED", service.reserve(request).status());
        assertEquals("REJECTED", service.reserve(request).status());
        assertEquals(10, inventory.findById("BOOK-1").orElseThrow().getAvailableUnits());
    }
}
