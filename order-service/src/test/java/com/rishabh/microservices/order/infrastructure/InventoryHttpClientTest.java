package com.rishabh.microservices.order.infrastructure;

import com.rishabh.microservices.contracts.InventoryReservationRequest;
import com.rishabh.microservices.contracts.InventoryReservationResponse;
import com.sun.net.httpserver.HttpServer;
import org.junit.jupiter.api.Test;
import org.springframework.web.client.RestClient;

import java.net.InetSocketAddress;

import static org.junit.jupiter.api.Assertions.assertEquals;

class InventoryHttpClientTest {
    @Test
    void mapsSynchronousHttpResponseToSharedContract() throws Exception {
        HttpServer server = HttpServer.create(new InetSocketAddress(0), 0);
        server.createContext("/api/inventory/reservations", exchange -> {
            byte[] response = "{\"requestId\":\"r-1\",\"status\":\"RESERVED\",\"remainingUnits\":8}"
                    .getBytes(java.nio.charset.StandardCharsets.UTF_8);
            exchange.getRequestBody().readAllBytes();
            exchange.getResponseHeaders().add("Content-Type", "application/json");
            exchange.sendResponseHeaders(200, response.length);
            exchange.getResponseBody().write(response);
            exchange.close();
        });
        server.start();
        try {
            InventoryHttpClient client = new InventoryHttpClient(RestClient.builder()
                    .baseUrl("http://localhost:" + server.getAddress().getPort()).build());

            InventoryReservationResponse response = client.reserve(
                    new InventoryReservationRequest("r-1", "BOOK-1", 2));

            assertEquals("RESERVED", response.status());
            assertEquals(8, response.remainingUnits());
        } finally {
            server.stop(0);
        }
    }
}
