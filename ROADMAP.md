# Spring Microservices Roadmap

## Implemented foundation

- [x] Independent order and inventory Spring Boot processes
- [x] Database per service
- [x] Shared versioned contract module
- [x] Synchronous RestClient adapter
- [x] Order idempotency key
- [x] Inventory reservation deduplication
- [x] Transactional outbox persistence
- [x] Saga orchestration and compensation
- [x] Ambiguous outcome/reconciliation state
- [x] Unit, service integration, real HTTP and failure tests
- [x] Separate ports and Actuator health

## Next Spring Cloud depth

- [ ] API Gateway
- [ ] Eureka/service discovery
- [ ] Config Server and secret separation
- [ ] Resilience4j timeout/retry/circuit breaker/bulkhead
- [ ] OAuth2/OIDC service security
- [ ] Distributed tracing with OpenTelemetry
- [ ] Consumer-driven contract testing

## Learning 08 integration

- [ ] Kafka outbox relay
- [ ] Idempotent consumer inbox
- [ ] Retry topics and DLT
- [ ] RabbitMQ acknowledgements and DLX
- [ ] SQS standard/FIFO comparison
- [ ] CDC

## Delivery

- [ ] PostgreSQL/Testcontainers
- [ ] Docker Compose
- [ ] Kubernetes
- [ ] GitLab CI quality gates
