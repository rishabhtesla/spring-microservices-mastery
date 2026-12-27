# Solution Notes

Retry connect resets, selected 5xx and 429 only when operation is idempotent. Do not retry validation 4xx. Use bounded exponential backoff with jitter and total deadline. Circuit metrics include failure rate, slow calls, open transitions and rejected calls.
