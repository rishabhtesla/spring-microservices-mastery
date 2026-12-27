# Chapter 03: Synchronous REST

## Code

- `InventoryClient.java`
- `InventoryHttpClient.java`
- `InventoryHttpClientTest.java`
- Inventory controller and real HTTP integration test

A synchronous call is simple and gives an immediate answer, but it couples caller latency and availability to the dependency. The contract must define connect/read timeouts, status mapping, authentication, request IDs and retry policy.

The current RestClient adapter demonstrates serialization. It intentionally does not claim production resilience yet.

## Break/fix

Stop inventory service while order waits for a reservation. Explain timeout, thread consumption, failure propagation and why an infinite wait is unacceptable.
