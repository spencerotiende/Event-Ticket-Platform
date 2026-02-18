package com.spencerotiende.tickets.mappers;

import com.spencerotiende.tickets.domain.CreateEventRequest;
import com.spencerotiende.tickets.domain.CreateTicketTypeRequest;
import com.spencerotiende.tickets.domain.UpdateEventRequest;
import com.spencerotiende.tickets.domain.UpdateTicketTypeRequest;
import com.spencerotiende.tickets.domain.dtos.CreateEventRequestDto;
import com.spencerotiende.tickets.domain.dtos.CreateEventResponseDto;
import com.spencerotiende.tickets.domain.dtos.CreateTicketTypeRequestDto;
import com.spencerotiende.tickets.domain.dtos.GetEventDetailsResponseDto;
import com.spencerotiende.tickets.domain.dtos.GetEventDetailsTicketTypesResponseDto;
import com.spencerotiende.tickets.domain.dtos.GetPublishedEventDetailsResponseDto;
import com.spencerotiende.tickets.domain.dtos.GetPublishedEventDetailsTicketTypesResponseDto;
import com.spencerotiende.tickets.domain.dtos.ListEventResponseDto;
import com.spencerotiende.tickets.domain.dtos.ListEventTicketTypeResponseDto;
import com.spencerotiende.tickets.domain.dtos.ListPublishedEventResponseDto;
import com.spencerotiende.tickets.domain.dtos.UpdateEventRequestDto;
import com.spencerotiende.tickets.domain.dtos.UpdateEventResponseDto;
import com.spencerotiende.tickets.domain.dtos.UpdateTicketTypeRequestDto;
import com.spencerotiende.tickets.domain.dtos.UpdateTicketTypeResponseDto;
import com.spencerotiende.tickets.domain.entities.Event;
import com.spencerotiende.tickets.domain.entities.TicketType;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface EventMapper {

  CreateTicketTypeRequest fromDto(CreateTicketTypeRequestDto dto);

  CreateEventRequest fromDto(CreateEventRequestDto dto);

  CreateEventResponseDto toDto(Event event);

  ListEventTicketTypeResponseDto toDto(TicketType ticketType);

  ListEventResponseDto toListEventResponseDto(Event event);

  GetEventDetailsTicketTypesResponseDto toGetEventDetailsTicketTypesResponseDto(
      TicketType ticketType);

  GetEventDetailsResponseDto toGetEventDetailsResponseDto(Event event);

  UpdateTicketTypeRequest fromDto(UpdateTicketTypeRequestDto dto);

  UpdateEventRequest fromDto(UpdateEventRequestDto dto);

  UpdateTicketTypeResponseDto toUpdateTicketTypeResponseDto(TicketType ticketType);

  UpdateEventResponseDto toUpdateEventResponseDto(Event event);

  ListPublishedEventResponseDto toListPublishedEventResponseDto(Event event);

  GetPublishedEventDetailsTicketTypesResponseDto toGetPublishedEventDetailsTicketTypesResponseDto(
      TicketType ticketType);

  GetPublishedEventDetailsResponseDto toGetPublishedEventDetailsResponseDto(Event event);
}
