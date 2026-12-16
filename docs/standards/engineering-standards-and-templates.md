# Engineering Standards and Templates (Learning Draft)

## Architecture principles
- Prefer explicit bounded contexts and ownership.
- Keep service data private; integrate through APIs and events.
- Design for partial failure, idempotency, observability, and recovery.
- Measure quality attributes; do not invent targets.
- Record material architecture decisions in ADRs.

## ADR template
- ID and title
- Status: Proposed / Accepted / Rejected / Superseded
- Context and problem
- Decision drivers
- Alternatives
- Decision and rationale
- Positive and negative consequences
- Risks and mitigations
- Migration and operational implications

## Technical design template
1. Summary and scope
2. Requirements and constraints
3. Current state
4. Proposed design and diagrams
5. Data model and API/event contracts
6. Security and privacy
7. NFRs and capacity assumptions
8. Failure handling and observability
9. Migration, rollout and rollback
10. Testing and open questions

## Review checklist
- Are service boundaries and data ownership clear?
- Are latency, throughput, availability, RTO and RPO measurable?
- Are retries bounded and idempotency explicit?
- Are duplicate events and ordering handled?
- Are authn/authz and secrets addressed?
- Are dashboards, alerts, runbooks and recovery tested?

## API and event standards
Use versioned contracts, backward-compatible evolution, correlation IDs, explicit error models, schema validation, and consumer idempotency. Distinguish commands from facts/events.

## Security checklist
Apply least privilege, validate tokens, protect secrets, encrypt sensitive data, redact logs, audit privileged actions, and threat-model trust boundaries.

## Technology evaluation
Compare functional fit, reliability, performance, security, operability, team expertise, lifecycle cost, portability, and exit strategy. Document assumptions and rejected alternatives.
