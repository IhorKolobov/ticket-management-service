package com.pleased.ticketing.dto;

import java.time.Instant;
import java.util.UUID;

public record TicketResponseDto(
        UUID ticketId,
        String subject,
        String description,
        String status,
        String userId,
        String assigneeId,
        Instant createdAt,
        Instant updatedAt
) {
}
