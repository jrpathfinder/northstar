# ADR-0001: Reliable publication of database changes as events

- Status: Proposed
- Decision owner: To be assigned

## Context
A database write followed by a Kafka publish can fail between operations, leaving state and events inconsistent.

## Options
1. Publish directly after committing the database transaction.
2. Transactional outbox with polling or CDC (for example, Debezium).
3. Distributed transactions across database and broker.

## Recommendation for evaluation
Evaluate an outbox: commit business state and an outbox record in one local transaction. Consumers must be idempotent because delivery may repeat.

## Consequences and open questions
Outbox retention, cleanup, monitoring, replay, schema governance, ordering, partition keys and poison-message behavior need design. Choose polling or CDC based on latency and operational expertise.

Do not mark Accepted until reviewed by engineering and operations.
