package org.gnsg.v1.service.mapper;

import org.gnsg.v1.domain.AnandKarajBooking;
import org.gnsg.v1.domain.Booking;
import org.gnsg.v1.domain.GranthiSingh;
import org.gnsg.v1.domain.RosterDuty;
import org.gnsg.v1.service.dto.AnandKarajBookingDTO;
import org.gnsg.v1.service.dto.BookingDTO;
import org.gnsg.v1.service.dto.GranthiSinghDTO;
import org.gnsg.v1.service.dto.RosterDutyDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link RosterDuty} and its DTO {@link RosterDutyDTO}.
 */
@Mapper(componentModel = "spring")
public interface RosterDutyMapper extends EntityMapper<RosterDutyDTO, RosterDuty> {
    @Mapping(target = "assignedGranthi", source = "assignedGranthi", qualifiedByName = "granthiSinghFullName")
    @Mapping(target = "booking", source = "booking", qualifiedByName = "bookingReferenceNo")
    @Mapping(target = "anandKarajBooking", source = "anandKarajBooking", qualifiedByName = "anandKarajBookingReferenceNo")
    RosterDutyDTO toDto(RosterDuty s);

    @Named("granthiSinghFullName")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "fullName", source = "fullName")
    GranthiSinghDTO toDtoGranthiSinghFullName(GranthiSingh granthiSingh);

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
