package com.pleased.ticketing.service.impl;

import com.pleased.ticketing.dto.TicketResponseDto;
import com.pleased.ticketing.service.TicketFetcher;
import com.pleased.ticketing.service.TicketService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service("ROLE_USER")
public class UserTicketFetcher implements TicketFetcher {

    private final TicketService ticketService;

    public UserTicketFetcher(TicketService ticketService) {
        this.ticketService = ticketService;
    }

    @Override
    public List<TicketResponseDto> fetchTickets(String userId) {
        return ticketService.getTicketsByUser(userId);
    }
}
