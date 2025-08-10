package com.pleased.ticketing.service.impl;

import com.pleased.ticketing.dto.CreateTicketRequestDto;
import com.pleased.ticketing.dto.TicketResponseDto;
import com.pleased.ticketing.mapper.TicketMapper;
import com.pleased.ticketing.model.Ticket;
import com.pleased.ticketing.model.TicketStatus;
import com.pleased.ticketing.repository.TicketRepository;
import com.pleased.ticketing.service.TicketService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TicketServiceImpl implements TicketService {

    private final TicketRepository ticketRepository;
    private final TicketMapper ticketMapper;

    @Override
    public TicketResponseDto createTicket(CreateTicketRequestDto request, String userId) {
        Ticket ticket = new Ticket(
                UUID.randomUUID(),
                request.subject(),
                request.description(),
                TicketStatus.OPEN,
                userId,
                request.assigneeId(),
                Instant.now(),
                Instant.now()
        );
        Ticket saved = ticketRepository.save(ticket);
        return ticketMapper.toDto(saved);
    }

    @Override
    public List<TicketResponseDto> getTicketsByUser(String userId) {
        return ticketRepository.findByUserId(userId).stream()
                .map(ticketMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<TicketResponseDto> getTicketsByAssignee(String assigneeId) {
        return ticketRepository.findByAssigneeId(assigneeId).stream()
                .map(ticketMapper::toDto)
                .collect(Collectors.toList());
    }
}
