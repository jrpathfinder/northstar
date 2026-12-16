package com.northstar.books.contracts.events;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

/** Illustrative versioned contract; compatibility policy remains to be agreed. */
public record OrderCreatedV1(
    UUID eventId,
    UUID orderId,
    String customerId,
    Instant occurredAt,
    String currency,
    BigDecimal totalAmount,
    List<OrderLineV1> lines
) {
    public OrderCreatedV1 {
        lines = List.copyOf(lines);
    }

    public record OrderLineV1(String productId, int quantity, BigDecimal unitPrice) { }
}
