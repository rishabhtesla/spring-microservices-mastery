# Microservices Glossary

## Bounded context

A boundary within which a domain model and terminology have one consistent meaning.

## Idempotency key

A stable identifier for one logical request. The service stores/looks up the original result so retries do not repeat effects.

## Outbox

A table storing event publication intent in the same database transaction as business data.

## Saga

A distributed workflow composed of local transactions and compensating actions.

## Compensation

A new committed action that counteracts an earlier committed action. It is not a rollback of another service's database transaction.

## Circuit breaker

A state machine that temporarily rejects calls after repeated failures, allowing a dependency time to recover.

## Reconciliation

A process that resolves ambiguous or inconsistent distributed outcomes using authoritative records.
