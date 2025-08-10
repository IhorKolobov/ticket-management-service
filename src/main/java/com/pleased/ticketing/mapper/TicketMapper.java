package com.pleased.ticketing.mapper;


import com.pleased.ticketing.dto.TicketResponseDto;
import com.pleased.ticketing.model.Ticket;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface TicketMapper {

    TicketResponseDto toDto(Ticket ticket);
}
