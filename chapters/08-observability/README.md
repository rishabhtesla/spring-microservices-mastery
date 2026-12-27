# Chapter 08: Microservice Observability

Each service exposes Actuator health and metrics on a separate port. Production systems also propagate trace/request IDs across HTTP and message headers.

Key signals:

- Request rate, errors and latency by route/service.
- Downstream call latency/status/timeout.
- Database pool and transaction behavior.
- Outbox pending count/age.
- Idempotency duplicate count.
- Saga state, compensation and reconciliation backlog.

Avoid IDs as metric tags because unbounded cardinality damages the metrics system. IDs belong in logs/traces.

## Break/fix

Tag every metric with orderId. Explain memory/cardinality impact.
