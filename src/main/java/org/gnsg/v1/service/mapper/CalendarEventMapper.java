package org.gnsg.v1.service.mapper;

import org.gnsg.v1.domain.AnandKarajBooking;
import org.gnsg.v1.domain.Booking;
import org.gnsg.v1.domain.CalendarEvent;
import org.gnsg.v1.domain.RosterDuty;
import org.gnsg.v1.service.dto.AnandKarajBookingDTO;
import org.gnsg.v1.service.dto.BookingDTO;
import org.gnsg.v1.service.dto.CalendarEventDTO;
import org.gnsg.v1.service.dto.RosterDutyDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link CalendarEvent} and its DTO {@link CalendarEventDTO}.
 */
@Mapper(componentModel = "spring")
public interface CalendarEventMapper extends EntityMapper<CalendarEventDTO, CalendarEvent> {
    @Mapping(target = "booking", source = "booking", qualifiedByName = "bookingReferenceNo")
    @Mapping(target = "anandKarajBooking", source = "anandKarajBooking", qualifiedByName = "anandKarajBookingReferenceNo")
    @Mapping(target = "rosterDuty", source = "rosterDuty", qualifiedByName = "rosterDutyId")
    CalendarEventDTO toDto(CalendarEvent s);

    @Named("bookingReferenceNo")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "referenceNo", source = "referenceNo")
    BookingDTO toDtoBookingReferenceNo(Booking booking);

    @Named("anandKarajBookingReferenceNo")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "referenceNo", source = "referenceNo")
    AnandKarajBookingDTO toDtoAnandKarajBookingReferenceNo(AnandKarajBooking anandKarajBooking);

    @Named("rosterDutyId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    RosterDutyDTO toDtoRosterDutyId(RosterDuty rosterDuty);
}
