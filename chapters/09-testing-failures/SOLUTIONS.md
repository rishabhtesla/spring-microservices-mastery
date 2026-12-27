# Solution Notes

Mock outbox repository to throw in a Spring transaction integration test, then assert no order remains. For concurrency, use two workers plus a latch and translate the losing unique constraint to reload. For ambiguity, query reservation by request ID instead of issuing a new unrelated reservation.
