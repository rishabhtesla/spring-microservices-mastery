# Microservices Code Index

Use browser search on this page to find a concept, then open its code or tests directly.

| Concept | Source | Tests |
|---|---|---|
| Shared event contract | [OrderCreatedEvent](shared-contracts/src/main/java/com/rishabh/microservices/contracts/OrderCreatedEvent.java) | constructor validation |
| Order ownership | [OrderEntity](order-service/src/main/java/com/rishabh/microservices/order/domain/OrderEntity.java) | [Order service integration](order-service/src/test/java/com/rishabh/microservices/order/integration/OrderServiceIntegrationTest.java) |
| Order idempotency/outbox | [OrderApplicationService](order-service/src/main/java/com/rishabh/microservices/order/application/OrderApplicationService.java) | [Order HTTP integration](order-service/src/test/java/com/rishabh/microservices/order/integration/OrderHttpIntegrationTest.java) |
| Outbox row | [OutboxEvent](order-service/src/main/java/com/rishabh/microservices/order/domain/OutboxEvent.java) | [Order service integration](order-service/src/test/java/com/rishabh/microservices/order/integration/OrderServiceIntegrationTest.java) |
| Synchronous HTTP client | [InventoryHttpClient](order-service/src/main/java/com/rishabh/microservices/order/infrastructure/InventoryHttpClient.java) | [Client test](order-service/src/test/java/com/rishabh/microservices/order/infrastructure/InventoryHttpClientTest.java) |
| Inventory ownership | [InventoryItem](inventory-service/src/main/java/com/rishabh/microservices/inventory/domain/InventoryItem.java) | [Inventory service test](inventory-service/src/test/java/com/rishabh/microservices/inventory/application/InventoryApplicationServiceTest.java) |
| Reservation idempotency | [InventoryApplicationService](inventory-service/src/main/java/com/rishabh/microservices/inventory/application/InventoryApplicationService.java) | [Service test](inventory-service/src/test/java/com/rishabh/microservices/inventory/application/InventoryApplicationServiceTest.java), [HTTP test](inventory-service/src/test/java/com/rishabh/microservices/inventory/integration/InventoryHttpIntegrationTest.java) |
| Saga orchestration | [OrderSaga](saga-lab/src/main/java/com/rishabh/microservices/saga/OrderSaga.java) | [Saga tests](saga-lab/src/test/java/com/rishabh/microservices/saga/OrderSagaTest.java) |
| Compensation | [Payment rejection branch](saga-lab/src/main/java/com/rishabh/microservices/saga/OrderSaga.java) | [Compensation test](saga-lab/src/test/java/com/rishabh/microservices/saga/OrderSagaTest.java) |
| Ambiguous outcome | [Reconciliation outcome](saga-lab/src/main/java/com/rishabh/microservices/saga/OrderSaga.java) | [Ambiguity test](saga-lab/src/test/java/com/rishabh/microservices/saga/OrderSagaTest.java) |
