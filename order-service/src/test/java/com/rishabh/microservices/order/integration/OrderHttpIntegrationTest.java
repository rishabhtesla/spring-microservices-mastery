package com.rishabh.microservices.order.integration;

import com.rishabh.microservices.order.OrderServiceApplication;
import com.rishabh.microservices.order.domain.OrderRepository;
import com.rishabh.microservices.order.domain.OutboxRepository;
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

@SpringBootTest(classes = OrderServiceApplication.class, webEnvironment = RANDOM_PORT)
class OrderHttpIntegrationTest {
    @LocalServerPort int port;
    @Autowired OrderRepository orders;
    @Autowired OutboxRepository outbox;

    @BeforeEach
    void clearDatabase() {
        outbox.deleteAll();
        orders.deleteAll();
    }

    @Test
    void repeatedHttpRequestWithSameKeyReturnsSameOrderAndOneOutboxIntent() throws Exception {
        String body = "{\"sku\":\"BOOK-1\",\"quantity\":2,\"total\":20.00}";

        HttpResponse<String> first = create("client-operation-1", body);
        HttpResponse<String> retry = create("client-operation-1", body);

        assertEquals(201, first.statusCode());
        assertEquals(201, retry.statusCode());
        assertEquals(first.body(), retry.body());
        assertTrue(first.body().contains("\"status\":\"PENDING\""));
        assertEquals(1L, orders.count());
        assertEquals(1L, outbox.count());
    }

    private HttpResponse<String> create(String idempotencyKey, String body) throws Exception {
        HttpRequest request = HttpRequest.newBuilder(
                        URI.create("http://localhost:" + port + "/api/orders"))
                .header("Content-Type", "application/json")
                .header("Idempotency-Key", idempotencyKey)
                .POST(HttpRequest.BodyPublishers.ofString(body))
                .build();
        return HttpClient.newHttpClient().send(request, HttpResponse.BodyHandlers.ofString());
    }
}
