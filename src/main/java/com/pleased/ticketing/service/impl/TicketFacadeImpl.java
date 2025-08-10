package com.pleased.ticketing.service.impl;

import com.pleased.ticketing.dto.TicketResponseDto;
import com.pleased.ticketing.service.TicketFacade;
import com.pleased.ticketing.service.TicketFetcher;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

import static com.pleased.ticketing.common.ExceptionMessages.NO_TICKET_FETCHER_AVAILABLE_FOR_ROLE;


@Service
@RequiredArgsConstructor
public class TicketFacadeImpl implements TicketFacade {

    private final Map<String, TicketFetcher> ticketFetchers;

    @Override
    public List<TicketResponseDto> fetchTicketsForUser(String userId, String role) {
        TicketFetcher fetcher = ticketFetchers.get(role);
        if (fetcher == null) {
            throw new IllegalArgumentException(NO_TICKET_FETCHER_AVAILABLE_FOR_ROLE + role);
        }
        return fetcher.fetchTickets(userId);
    }
}
