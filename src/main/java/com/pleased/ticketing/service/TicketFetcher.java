package com.pleased.ticketing.service;

import com.pleased.ticketing.dto.TicketResponseDto;

import java.util.List;

public interface TicketFetcher {

    List<TicketResponseDto> fetchTickets(String userId);
}
