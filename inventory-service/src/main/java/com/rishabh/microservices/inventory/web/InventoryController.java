package com.rishabh.microservices.inventory.web;

import com.rishabh.microservices.contracts.InventoryReservationRequest;
import com.rishabh.microservices.contracts.InventoryReservationResponse;
import com.rishabh.microservices.inventory.application.InventoryApplicationService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/inventory/reservations")
public class InventoryController {
    private final InventoryApplicationService service;

    public InventoryController(InventoryApplicationService service) {
        this.service = service;
    }

    /** Repeating the same requestId returns the same response and consumes no extra stock. */
    @PostMapping
    public InventoryReservationResponse reserve(
            @Valid @RequestBody InventoryReservationRequest request) {
        return service.reserve(request);
    }
}
