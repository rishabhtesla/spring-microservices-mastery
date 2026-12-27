# Chapter 06: Saga Compensation

## Code

- `saga-lab/.../OrderSaga.java`
- `OrderSagaTest.java`

A saga coordinates local transactions. Inventory reservation commits before payment. If payment declines, inventory release is a new compensating transaction.

A timeout is ambiguous: payment may have committed but response was lost. The saga returns `REQUIRES_RECONCILIATION` rather than blindly releasing inventory after a possibly successful charge.

Orchestration centralizes sequence and state; choreography distributes reactions through events. Each has coupling and observability trade-offs.

## Break/fix

On every payment exception, release inventory and reject order. Explain the incorrect outcome when charge succeeded but response timed out.
