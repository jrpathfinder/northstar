# ADR-0002: Synchronous APIs and asynchronous domain events

- Status: Proposed

## Context
Some interactions require an immediate answer; others can proceed asynchronously.

## Options
1. REST for all communication.
2. Kafka events for all communication.
3. Hybrid: synchronous APIs for immediate queries/decisions and events for downstream reactions.

## Recommendation for evaluation
Evaluate the hybrid approach. Define timeout budgets, bounded retries, circuit breakers, event versioning, idempotent consumers, replay procedures, correlation IDs and failure behavior.

This ADR is Proposed, not an approved decision.
