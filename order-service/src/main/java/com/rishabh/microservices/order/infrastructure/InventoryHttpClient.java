package com.rishabh.microservices.order.infrastructure;

import com.rishabh.microservices.contracts.InventoryReservationRequest;
import com.rishabh.microservices.contracts.InventoryReservationResponse;
import org.springframework.http.MediaType;
import org.springframework.web.client.RestClient;

import java.util.Objects;

/** RestClient adapter demonstrating an explicit service-to-service HTTP boundary. */
public final class InventoryHttpClient implements InventoryClient {
    private final RestClient client;

    public InventoryHttpClient(RestClient client) {
        this.client = Objects.requireNonNull(client);
    }

    @Override
    public InventoryReservationResponse reserve(InventoryReservationRequest request) {
        return client.post()
                .uri("/api/inventory/reservations")
                .contentType(MediaType.APPLICATION_JSON)
                .body(request)
                .retrieve()
                .body(InventoryReservationResponse.class);
    }
}
