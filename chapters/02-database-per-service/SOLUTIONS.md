# Solution Notes

Build a local projection from inventory events, mark its freshness, and keep inventory authoritative for stock. Each service credential should access only its own schema. Cross-service reports belong in a reporting/read model rather than production-table joins.
