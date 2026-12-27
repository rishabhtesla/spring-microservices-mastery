# Solution Notes

Use availability/latency SLOs with error-budget windows. Alert on oldest pending outbox age, not only row count. Use OpenTelemetry instrumentation and standard trace headers; keep business IDs as log fields.
