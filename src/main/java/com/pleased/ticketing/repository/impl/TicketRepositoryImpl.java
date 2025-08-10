package com.pleased.ticketing.repository.impl;

import com.pleased.ticketing.model.Ticket;
import com.pleased.ticketing.repository.TicketRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

@Repository
public class TicketRepositoryImpl implements TicketRepository {

    private final Map<UUID, Ticket> tickets = new ConcurrentHashMap<>();

    @Override
    public Ticket save(Ticket ticket) {
        tickets.put(ticket.ticketId(), ticket);
        return ticket;
    }

    @Override
    public List<Ticket> findByUserId(String userId) {
        return tickets.values().stream()
                .filter(ticket -> userId.equals(ticket.userId()))
                .collect(Collectors.toList());
    }

    @Override
    public List<Ticket> findByAssigneeId(String assigneeId) {
        return tickets.values().stream()
                .filter(ticket -> assigneeId.equals(ticket.assigneeId()))
                .collect(Collectors.toList());
    }
}
