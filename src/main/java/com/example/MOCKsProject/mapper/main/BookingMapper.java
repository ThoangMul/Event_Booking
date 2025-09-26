package com.example.MOCKsProject.mapper.main;

import com.example.MOCKsProject.dto.booking.BookingRequest;
import com.example.MOCKsProject.dto.booking.BookingResponse;
import com.example.MOCKsProject.entity.booking.Booking;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.springframework.stereotype.Component;

@Mapper(componentModel = "spring")
@Component
public interface BookingMapper {

    // Map Booking entity -> BookingResponse
    @Mapping(target = "bookingId", source = "id")
    @Mapping(target = "event.id", source = "event.id")
    @Mapping(target = "event.title", source = "event.title")
    @Mapping(target = "event.dateTime", source = "event.dateTime")
    @Mapping(target = "event.location", source = "event.location")
    //@Mapping(target = "createdAt", source = "createdAt")
    BookingResponse toResponse(Booking booking);

    // Map BookingRequest -> Booking entity
    @Mapping(target = "event.id", source = "eventId")
    @Mapping(target = "quantity", source = "quantity")
    Booking toEntity(BookingRequest bookingRequest);
}
