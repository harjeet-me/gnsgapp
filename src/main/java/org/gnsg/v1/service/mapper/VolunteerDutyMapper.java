package org.gnsg.v1.service.mapper;

import org.gnsg.v1.domain.AnandKarajBooking;
import org.gnsg.v1.domain.Booking;
import org.gnsg.v1.domain.VolunteerDuty;
import org.gnsg.v1.service.dto.AnandKarajBookingDTO;
import org.gnsg.v1.service.dto.BookingDTO;
import org.gnsg.v1.service.dto.VolunteerDutyDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link VolunteerDuty} and its DTO {@link VolunteerDutyDTO}.
 */
@Mapper(componentModel = "spring")
public interface VolunteerDutyMapper extends EntityMapper<VolunteerDutyDTO, VolunteerDuty> {
    @Mapping(target = "booking", source = "booking", qualifiedByName = "bookingReferenceNo")
    @Mapping(target = "anandKarajBooking", source = "anandKarajBooking", qualifiedByName = "anandKarajBookingReferenceNo")
    VolunteerDutyDTO toDto(VolunteerDuty s);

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
}
