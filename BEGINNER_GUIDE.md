# Beginner Guide: From One Service to Microservices

## First principle

A microservice is not just a separate controller. It owns:

- A business capability.
- Its own data and invariants.
- A deployable process.
- A network contract.
- Its own failures and observability.

## Why this repository has multiple modules

```text
shared-contracts   wire event/request values only
order-service      owns orders and outbox rows
inventory-service  owns stock and reservation records
saga-lab           teaches distributed coordination policy without infrastructure noise
```

## Read in this order

1. `OrderEntity` and `InventoryItem` to see separate ownership.
2. `OrderApplicationService` to see idempotency and outbox atomicity.
3. `InventoryApplicationService` to see stable duplicate-request results.
4. `InventoryHttpClient` to see the network boundary.
5. `OrderSaga` to see compensation and ambiguous failure.
6. Tests to see failure contracts.

## Important vocabulary

- **Local transaction:** atomic work in one database.
- **Distributed workflow:** work spanning independently committed services.
- **Idempotency:** retrying the same logical request does not repeat its business effect.
- **Outbox:** business row and event intent written in one local transaction.
- **Compensation:** a new action that semantically reverses an earlier committed action.
- **Ambiguous outcome:** caller timed out and cannot know whether remote work committed.

## What not to assume

- A timeout does not prove failure.
- A retry is not automatically safe.
- HTTP 200 does not make a distributed transaction atomic.
- A local event is not durable messaging.
- Sharing one database removes service autonomy and couples deployment.
