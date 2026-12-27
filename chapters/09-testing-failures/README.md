# Chapter 09: Testing Failure Modes

## Implemented tests

- Order transaction writes order + outbox.
- Duplicate order key creates one order/outbox.
- RestClient maps a real local HTTP response.
- Duplicate inventory request decrements once.
- Rejected reservation remains stable on retry.
- Real inventory HTTP endpoint persists reservation.
- Saga success order is verified.
- Payment decline triggers release compensation.
- Ambiguous payment timeout avoids unsafe compensation.

Microservice tests must cover failure windows, not only service startup. A green `contextLoads` test proves almost nothing about delivery semantics.

## Failure-lab progression

Later broker/container labs will kill dependencies between commit and acknowledgment, verify durable outbox/inbox records, accumulate consumer lag, and recover without duplicate business effects.
