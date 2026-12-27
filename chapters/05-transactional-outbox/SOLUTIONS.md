# Solution Notes

Index pending rows by published/created time. Claim with locking or conditional update. If send succeeds and marking fails, retry may duplicate; event ID plus consumer inbox makes the business effect idempotent. Do not claim exactly-once network delivery.
