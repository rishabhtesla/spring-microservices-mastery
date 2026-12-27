package com.rishabh.microservices.inventory.application;

import com.rishabh.microservices.contracts.InventoryReservationRequest;
import com.rishabh.microservices.contracts.InventoryReservationResponse;
import com.rishabh.microservices.inventory.domain.InventoryItem;
import com.rishabh.microservices.inventory.domain.InventoryRepository;
import com.rishabh.microservices.inventory.domain.ReservationRecord;
import com.rishabh.microservices.inventory.domain.ReservationRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Objects;

/** Owns stock changes and stores a stable result for every request ID. */
@Service
public class InventoryApplicationService {
    private final InventoryRepository inventory;
    private final ReservationRepository reservations;

    public InventoryApplicationService(InventoryRepository inventory,
                                       ReservationRepository reservations) {
        this.inventory = Objects.requireNonNull(inventory);
        this.reservations = Objects.requireNonNull(reservations);
    }

    @Transactional
    public InventoryReservationResponse reserve(InventoryReservationRequest request) {
        return reservations.findById(request.requestId())
                .map(this::toResponse)
                .orElseGet(() -> reserveFirstAttempt(request));
    }

    private InventoryReservationResponse reserveFirstAttempt(InventoryReservationRequest request) {
        InventoryItem item = inventory.findById(request.sku())
                .orElseThrow(() -> new UnknownSkuException(request.sku()));
        boolean reserved = item.reserve(request.quantity());
        String status = reserved ? "RESERVED" : "REJECTED";
        ReservationRecord record = reservations.save(ReservationRecord.result(
                request.requestId(), request.sku(), request.quantity(), status, item.getAvailableUnits()));
        return toResponse(record);
    }

    /** Duplicate requests return the persisted original result without changing stock again. */
    private InventoryReservationResponse toResponse(ReservationRecord record) {
        return new InventoryReservationResponse(
                record.getRequestId(), record.getStatus(), record.getRemainingUnits());
    }

    public static final class UnknownSkuException extends RuntimeException {
        private static final long serialVersionUID = 1L;
        public UnknownSkuException(String sku) { super("unknown SKU: " + sku); }
    }
}
