package com.pleased.ticketing.service;

import com.pleased.ticketing.dto.CreateTicketRequestDto;
import com.pleased.ticketing.dto.TicketResponseDto;

import java.util.List;

public interface TicketService {

    TicketResponseDto createTicket(CreateTicketRequestDto request, String userId);

    List<TicketResponseDto> getTicketsByUser(String userId);

    List<TicketResponseDto> getTicketsByAssignee(String assigneeId);
}
