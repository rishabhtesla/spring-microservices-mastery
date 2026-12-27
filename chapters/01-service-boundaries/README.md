# Chapter 01: Service Boundaries

## Code

- `order-service/.../OrderEntity.java`
- `inventory-service/.../InventoryItem.java`
- `shared-contracts/...`

Order service owns order lifecycle. Inventory service owns stock. Neither service reads the other's tables. A shared contract contains wire values, not shared entities or repositories.

A useful boundary groups behavior with the data whose invariants it protects. Splitting by technical layer alone creates distributed coupling without business autonomy.

## Break/fix

Add inventory columns to `OrderEntity`. Explain how inventory deployment and order schema now change together and how concurrent stock updates become unsafe.
