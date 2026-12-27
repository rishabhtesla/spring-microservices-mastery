# Chapter 04: Idempotency

## Code

- `OrderApplicationService.create`
- unique `OrderEntity.idempotencyKey`
- `InventoryApplicationService.reserve`
- `ReservationRecord`

A client can time out after the server commits. Retrying without an idempotency key creates duplicates. Order service returns the existing order for the same key. Inventory stores both successful and rejected reservation results so repeated request IDs never consume stock twice.

Application lookup improves normal retries; a database uniqueness constraint protects concurrent duplicate insertion. Production code must translate that race's unique-constraint exception into the original result.

## Break/fix

Remove reservation lookup and send the same request twice. Observe stock decrement twice.
