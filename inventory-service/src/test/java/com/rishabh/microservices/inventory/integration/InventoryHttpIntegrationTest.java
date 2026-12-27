package com.rishabh.microservices.inventory.integration;

import com.rishabh.microservices.inventory.InventoryServiceApplication;
import com.rishabh.microservices.inventory.domain.InventoryItem;
import com.rishabh.microservices.inventory.domain.InventoryRepository;
import com.rishabh.microservices.inventory.domain.ReservationRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.boot.test.context.SpringBootTest.WebEnvironment.RANDOM_PORT;

@SpringBootTest(classes = InventoryServiceApplication.class, webEnvironment = RANDOM_PORT)
class InventoryHttpIntegrationTest {
    @LocalServerPort int port;
    @Autowired InventoryRepository inventory;
    @Autowired ReservationRepository reservations;

    @BeforeEach
    void resetStock() {
        reservations.deleteAll();
        inventory.deleteAll();
        inventory.save(InventoryItem.create("BOOK-1", 10));
    }

    @Test
    void realHttpRequestReservesAndReturnsStableRemainingStock() throws Exception {
        String json = "{\"requestId\":\"http-1\",\"sku\":\"BOOK-1\",\"quantity\":2}";
        HttpRequest request = HttpRequest.newBuilder(URI.create(
                        "http://localhost:" + port + "/api/inventory/reservations"))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(json))
                .build();

        HttpResponse<String> response = HttpClient.newHttpClient()
                .send(request, HttpResponse.BodyHandlers.ofString());

        assertEquals(200, response.statusCode());
        assertTrue(response.body().contains("\"status\":\"RESERVED\""));
        assertTrue(response.body().contains("\"remainingUnits\":8"));
    }
}
