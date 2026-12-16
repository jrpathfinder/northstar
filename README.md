# Northstar Books — Learning Reference Platform

> **Status: Draft learning scaffold. Not production-ready.**
>
> Northstar Books is a fictional online bookstore used to exercise the Architecture & System Design Assistant. All business data, targets, decisions, and examples are synthetic.

A Java 21 / Spring Boot multi-module starter for exploring enterprise microservices, API design, event-driven integration, data ownership, reliability, and architecture governance.

## Goals

- Provide a consistent source-code repository that complements the Northstar Books architecture-learning dataset.
- Make service boundaries and event contracts explicit.
- Keep architecture decisions traceable through Proposed ADRs.
- Provide a reproducible local development baseline for Java engineers.
- Give architecture-review tooling source code, contracts, deployment examples, and standards to inspect.

## Technology baseline

| Area | Baseline |
|---|---|
| Language | Java 21 |
| Framework | Spring Boot 3.4.2 |
| Build | Maven multi-module |
| Messaging target | Apache Kafka (local KRaft broker) |
| Relational database target | PostgreSQL 16 |
| Local orchestration | Docker Compose |
| CI | GitHub Actions |

These are learning defaults, not mandatory technology decisions for a real product. Review dependency versions and organizational support policies before adopting them elsewhere.

## Planned structure

- `services/catalog-service` — product catalogue and search boundary.
- `services/inventory-service` — stock and reservation boundary.
- `services/order-service` — order lifecycle and orchestration.
- `services/payment-service` — payment attempts and provider integration boundary.
- `services/notification-service` — event-driven customer notifications.
- `libs/event-contracts` — versioned event contracts.
- `docs/architecture` — system context, service responsibilities, data flows, and NFR questions.
- `docs/decisions` — Proposed architecture decision records.
- `infra` — local-only development dependencies.

## Architecture at a glance

```mermaid
flowchart LR
    Customer[Customer] --> Web[Storefront / Client]
    Web --> Catalog[Catalog Service]
    Web --> Order[Order Service]
    Order --> Inventory[Inventory Service]
    Order --> Payment[Payment Service]
    Order --> Kafka[(Kafka)]
    Inventory --> Kafka
    Payment --> Kafka
    Kafka --> Notification[Notification Service]
    Catalog --> CatalogDB[(Catalog data)]
    Order --> OrderDB[(Order data)]
    Inventory --> InventoryDB[(Inventory data)]
    Payment --> PaymentDB[(Payment data)]
```

This is a target learning view, not proof that all flows are implemented.

## Scope and limitations

The repository is an architecture-first scaffold. Service entry points, basic health endpoints, shared event examples, local infrastructure, architecture documentation, and Proposed ADRs are included. Business workflows, persistence, authentication, event publishing/consuming, and production deployment require further implementation.

Do not interpret this scaffold as a functioning bookstore or validated production architecture. Non-functional targets are intentionally TBD until explicitly agreed.

## Learning exercises

1. Review service boundaries and challenge whether the decomposition is justified.
2. Design order placement with inventory reservation and payment authorization.
3. Evaluate Transactional Outbox and CDC, including idempotent event consumption.
4. Define API authentication and service-to-service authorization.
5. Establish measurable throughput, P95/P99 latency, availability, RTO, and RPO targets.
6. Review failure recovery, compensation, reconciliation, and replay procedures.

## Safety and data notice

This is a fictional learning project. Never commit credentials, customer data, production logs, private keys, real API tokens, or company-confidential architecture material. Local Compose credentials are placeholders and must never be reused outside a disposable development environment.

## License

MIT. See `LICENSE`.
