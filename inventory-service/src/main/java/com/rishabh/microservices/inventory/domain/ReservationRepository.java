package com.rishabh.microservices.inventory.domain;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ReservationRepository extends JpaRepository<ReservationRecord, String> {
}
