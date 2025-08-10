package com.pleased.ticketing.service;

import com.pleased.ticketing.dto.TicketResponseDto;

import java.util.List;

public interface TicketFacade {

    List<TicketResponseDto> fetchTicketsForUser(String userId, String role);
}
