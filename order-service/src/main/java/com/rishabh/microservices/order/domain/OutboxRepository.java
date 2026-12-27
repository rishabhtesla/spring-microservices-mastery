package com.rishabh.microservices.order.domain;

import org.springframework.data.jpa.repository.JpaRepository;

public interface OutboxRepository extends JpaRepository<OutboxEvent, String> {
    long countByPublishedFalse();
}
