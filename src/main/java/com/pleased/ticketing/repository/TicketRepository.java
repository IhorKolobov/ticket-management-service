package com.pleased.ticketing.repository;

import com.pleased.ticketing.model.Ticket;

import java.util.List;

public interface TicketRepository {

    Ticket save(Ticket ticket);

    List<Ticket> findByUserId(String userId);

    List<Ticket> findByAssigneeId(String assigneeId);
}
