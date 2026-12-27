# Commenting Guide

Comments explain distributed failure semantics.

Good:

```java
// A timeout does not prove that payment failed; the remote service may have
// committed and lost the response. Reconcile by operation ID before compensating.
```

Avoid comments that merely repeat `@Transactional`, `save`, or `if` syntax. Document ownership, durability, idempotency, timing ambiguity and why a compensation is safe.
