# Solution Notes

Create the RestClient with a request factory whose timeouts are external configuration. Translate known statuses in the adapter, not business service. Add `X-Request-Id` from the outer request context. Do not retry POST unless the request has server-enforced idempotency.
