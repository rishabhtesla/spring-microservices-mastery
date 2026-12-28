# Legacy Reference: Spring Microservices Mastery

A beginner-oriented microservices textbook built from independent Spring Boot services and a plain-Java Saga lab. It teaches service boundaries, database ownership, synchronous HTTP, idempotency, transactional outbox mechanics, compensation, resilience decisions, observability and failure testing without requiring Kafka or Docker for the foundation.

> **Superseded for curriculum study:** [Spring Microservices Masterclass](../spring-microservices-masterclass/README.md) is the canonical, complete microservices interview curriculum. This repository preserves its runnable code and history; no parallel curriculum expansion will be added here.

## Read before running

1. [Beginner guide](BEGINNER_GUIDE.md): request flow, ownership and distributed-systems vocabulary.
2. [Code index](CODE_INDEX.md): clickable source and test navigation.
3. [Glossary](GLOSSARY.md): interview definitions.
4. [Roadmap](ROADMAP.md): implemented versus planned capabilities.
5. [Commenting guide](docs/COMMENTING_GUIDE.md): how code explains failure semantics.

## Prerequisites

- JDK 17
- Maven 3.9+
- Ports 8081 and 8082 available

```bash
./scripts/doctor
./scripts/verify-all
```

## Architecture

```text
Client
  -> Order Service :8081 -> order database + outbox table
                         -> optional synchronous Inventory HTTP client

Client / workflow
  -> Inventory Service :8082 -> inventory database + reservation deduplication

Saga Lab
  -> inventory port -> payment port -> order status port
  -> compensation or reconciliation on failure
```

## Run both services

The scripts are blocking processes, so use two terminals.

Terminal 1:

```bash
./scripts/run-inventory
```

Terminal 2:

```bash
./scripts/run-order
```

Each service currently owns a separate disposable in-memory H2 database. Restarting a service clears its learning data. Production durability with PostgreSQL and migrations is a roadmap milestone.

## Try inventory idempotency

```bash
curl -X POST http://localhost:8082/api/inventory/reservations \
  -H 'Content-Type: application/json' \
  -d '{"requestId":"reservation-1","sku":"BOOK-1","quantity":2}'
```

Run the same command again. It returns the stored result and does not consume another two units.

## Try order idempotency and outbox creation

```bash
curl -X POST http://localhost:8081/api/orders \
  -H 'Content-Type: application/json' \
  -H 'Idempotency-Key: client-order-1' \
  -d '{"sku":"BOOK-1","quantity":2,"total":20.00}'
```

Repeat it with the same `Idempotency-Key`. The service returns the original order and creates no second outbox row.

Health endpoints:

```bash
curl http://localhost:8081/actuator/health
curl http://localhost:8082/actuator/health
```

## Chapters

| Chapter | Main question |
|---|---|
| [01 Service boundaries](chapters/01-service-boundaries/README.md) | Where should data and behavior be owned? |
| [02 Database per service](chapters/02-database-per-service/README.md) | Why must services avoid shared tables? |
| [03 Synchronous REST](chapters/03-synchronous-rest/README.md) | What failure modes appear in a direct service call? |
| [04 Idempotency](chapters/04-idempotency/README.md) | How can retries avoid duplicate business effects? |
| [05 Transactional outbox](chapters/05-transactional-outbox/README.md) | How is business data committed with publication intent? |
| [06 Saga compensation](chapters/06-saga-compensation/README.md) | How are independently committed steps coordinated? |
| [07 Resilience](chapters/07-resilience/README.md) | Which failures should timeout, retry, reject or reconcile? |
| [08 Observability](chapters/08-observability/README.md) | What must be visible across service boundaries? |
| [09 Testing failures](chapters/09-testing-failures/README.md) | How are duplicate, outage and ambiguous outcomes tested? |

## Honest boundary

This foundation intentionally does not pretend that an in-memory event is Kafka. The project demonstrates the outbox transaction pattern, but its H2 database is disposable and therefore not operationally durable across process/database restart. PostgreSQL/Testcontainers and migrations are planned before durability is claimed.

A broker relay, Kafka consumer, inbox table, DLT and consumer lag belong to Learning 08: Event-Driven Systems. Eureka, Gateway and Config Server remain later Spring Cloud additions after the reliability fundamentals are understood.
