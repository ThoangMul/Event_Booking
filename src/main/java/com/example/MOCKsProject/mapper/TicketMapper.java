package com.example.MOCKsProject.mapper;

import com.example.MOCKsProject.dto.ticket.TicketResponse;
import com.example.MOCKsProject.entity.booking.Booking;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface TicketMapper {
    TicketMapper INSTANCE = Mappers.getMapper(TicketMapper.class);

    @Mapping(source = "id", target = "ticketId")
    @Mapping(source = "event.id", target = "event.id")
    @Mapping(source = "event.title", target = "event.title")
    @Mapping(source = "event.dateTime", target = "event.dateTime")
    @Mapping(source = "event.location", target = "event.location")
    @Mapping(source = "quantity", target = "quantity")
    @Mapping(source = "status", target = "status")
    TicketResponse toResponse(Booking booking);
}
