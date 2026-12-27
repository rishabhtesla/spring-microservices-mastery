# Solution Notes

Store a request hash beside the key and reject conflicting reuse. Retention must exceed the client's retry horizon. On unique-key race, roll back, reload the winning row, compare request hash, and return its result.
