# Operational Model and NFR Questions

All targets below are TBD. Agree them with product, operations, security, and engineering before capacity planning or SLA claims.

| Attribute | Required measurement / decision |
|---|---|
| Throughput | Average and peak checkout RPS; event throughput |
| Latency | P50/P95/P99 for catalog and checkout |
| Availability | Service and end-to-end objectives |
| Recovery | RTO and RPO per bounded context |
| Scale | Users, catalog size, order volume and growth |
| Consistency | Inventory and payment/order guarantees |
| Durability | Backup/restore and Kafka retention |
| Security | Authentication, authorization, encryption, audit |
| Operability | Logs, metrics, traces, alerts, runbooks |
| Cost | Infrastructure budget and cost per order |

Operational topics: correlation IDs, redacted structured logs, RED metrics, consumer lag, readiness/liveness, bounded retries with jitter, idempotency, dead-letter handling, replay controls, backup/restore exercises, dashboards and on-call ownership.
