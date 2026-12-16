# System Context and Container View

Northstar Books is a fictional online bookstore. Customers browse books, place orders, reserve stock, pay, and receive notifications.

```mermaid
flowchart LR
  Customer[Customer] --> Storefront[Web / Mobile]
  Storefront --> Catalog[Catalog Service]
  Storefront --> Order[Order Service]
  Order --> Inventory[Inventory Service]
  Order --> Payment[Payment Service]
  Order --> Kafka[(Kafka)]
  Inventory --> Kafka
  Payment --> Kafka
  Kafka --> Notification[Notification Service]
  Catalog --> CatalogDB[(Catalog DB)]
  Order --> OrderDB[(Order DB)]
  Inventory --> InventoryDB[(Inventory DB)]
  Payment --> PaymentDB[(Payment DB)]
```

## Boundary assumptions
- Each service owns its data; other services use APIs or events.
- Use synchronous APIs only when an immediate answer is required.
- Events represent facts that have occurred; do not conflate commands and events.
- Production needs an API gateway, identity provider, secrets management, observability, and provider adapters.

## Open questions
- Is this service decomposition justified by independent scaling and ownership?
- What are the real traffic, latency, availability, retention, RTO and RPO targets?
- Which identity provider, API gateway, payment provider, and notification provider are approved?
