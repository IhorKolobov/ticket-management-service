package com.pleased.ticketing.model;

import java.time.Instant;
import java.util.UUID;

public record Ticket(
        UUID ticketId,
        String subject,
        String description,
        TicketStatus status,
        String userId,
        String assigneeId,
        Instant createdAt,
        Instant updatedAt
) {
}
