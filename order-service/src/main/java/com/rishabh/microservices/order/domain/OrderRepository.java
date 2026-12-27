package com.rishabh.microservices.order.domain;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface OrderRepository extends JpaRepository<OrderEntity, Long> {
    /** Returns the original result when a client safely retries the same request. */
    Optional<OrderEntity> findByIdempotencyKey(String idempotencyKey);
}
