# Chapter 07: Resilience Decisions

Resilience is policy, not an annotation collection.

- Timeout bounds waiting.
- Retry repeats a safe operation after selected transient failures.
- Circuit breaker temporarily rejects calls after repeated failures.
- Bulkhead limits one dependency's resource consumption.
- Rate limiter protects capacity.
- Fallback provides degraded behavior only when business-safe.

This foundation shows the decision points in `InventoryHttpClient` and Saga ambiguous outcomes. Resilience4j implementation is the next milestone, after semantics are understood.

## Break/fix

Retry every exception forever. Explain duplicate POST effects, retry storms, increased dependency load and unbounded latency.
