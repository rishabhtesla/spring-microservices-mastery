# Chapter 05: Transactional Outbox

## Code

- `OrderApplicationService.create`
- `OutboxEvent`
- `OutboxRepository`
- `OrderServiceIntegrationTest`

The dual-write problem occurs when code commits an order then publishes to a broker, or publishes then commits. A crash between operations leaves disagreement.

The outbox writes the order and publication intent in one local database transaction. A later relay publishes pending rows and marks them published. Consumers still need idempotency because relay retries can publish duplicates.

This foundation demonstrates atomic order/outbox persistence, not operational durability: its in-memory H2 database is cleared on restart. A persistent PostgreSQL database plus migrations is required before the intent survives process/database restarts. The broker relay remains a Learning 08 milestone.

## Break/fix

Remove outbox save. Simulate a crash after order commit and explain why no event can be reconstructed reliably.
