# ADR-0003: Data ownership by bounded context

- Status: Proposed

## Context
Shared-table access between independently deployed services creates schema coupling and unclear ownership.

## Options
1. Shared schema and tables.
2. One database server with separate schemas and service credentials.
3. Separate database instances where isolation, scale or compliance justifies the operational cost.

## Recommendation for evaluation
Each service owns its data model and is the only service allowed to write it. Other services use APIs or events. Physical isolation can evolve with operational needs.

Local Compose convenience is not equivalent to production isolation.
