package com.pleased.ticketing.controller;

import com.pleased.ticketing.dto.CreateTicketRequestDto;
import com.pleased.ticketing.dto.TicketResponseDto;
import com.pleased.ticketing.service.TicketFacade;
import com.pleased.ticketing.service.TicketService;
import com.pleased.ticketing.util.SecurityUtils;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import static com.pleased.ticketing.common.LogMessages.TICKET_SUCCESSFULLY_CREATED_BY_USER;
import static com.pleased.ticketing.common.LogMessages.USER_WITH_ROLE_IS_REQUESTING_TICKETS;

@RestController
@RequestMapping("/tickets")
@RequiredArgsConstructor
@Slf4j
public class TicketController {

    private final TicketService ticketService;
    private final SecurityUtils securityUtils;
    private final TicketFacade ticketFacade;

    @PostMapping
    @PreAuthorize("hasAuthority('ROLE_USER')")
    public ResponseEntity<TicketResponseDto> createTicket(@Valid @RequestBody CreateTicketRequestDto request) {
        String userId = securityUtils.getUserId();
        TicketResponseDto created = ticketService.createTicket(request, userId);
        log.info(TICKET_SUCCESSFULLY_CREATED_BY_USER, created.ticketId(), userId);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping
    @PreAuthorize("hasAnyAuthority('ROLE_USER', 'ROLE_AGENT')")
    public ResponseEntity<List<TicketResponseDto>> getTickets() {
        String userId = securityUtils.getUserId();
        String role = securityUtils.getUserRole();
        log.info(USER_WITH_ROLE_IS_REQUESTING_TICKETS, userId, role);
        List<TicketResponseDto> tickets = ticketFacade.fetchTicketsForUser(userId, role);
        return ResponseEntity.ok(tickets);
    }
}