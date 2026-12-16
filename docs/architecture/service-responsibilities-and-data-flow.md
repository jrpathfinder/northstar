# Service Responsibilities and Data Flow

| Service | Owns | Responsibilities |
|---|---|---|
| Catalog | Product descriptions, categories and candidate prices | Search and product details |
| Inventory | Stock and reservations | Availability, reserve, expire and release |
| Order | Order lifecycle and state | Validate and coordinate order workflow |
| Payment | Payment attempts and provider references | Authorize, capture and refund through PSP |
| Notification | Templates and delivery attempts | Notify customers from business events |

## Candidate checkout flow
```mermaid
sequenceDiagram
  actor Customer
  participant Order
  participant Inventory
  participant Payment
  participant Kafka
  participant Notify as Notification
  Customer->>Order: Create order (idempotency key)
  Order->>Inventory: Reserve items
  Inventory-->>Order: Reservation result
  Order->>Payment: Authorize payment
  Payment-->>Order: Authorization result
  Order->>Kafka: Publish OrderPlaced (target design)
  Kafka-->>Notify: Deliver event
  Notify-->>Customer: Confirmation
```

This is a proposal, not implemented behavior. Design timeout handling, compensation, outbox/CDC, duplicate delivery, retries, and reconciliation before implementation.
