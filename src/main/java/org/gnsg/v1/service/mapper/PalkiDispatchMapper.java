package org.gnsg.v1.service.mapper;

import org.gnsg.v1.domain.Booking;
import org.gnsg.v1.domain.PalkiDispatch;
import org.gnsg.v1.service.dto.BookingDTO;
import org.gnsg.v1.service.dto.PalkiDispatchDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link PalkiDispatch} and its DTO {@link PalkiDispatchDTO}.
 */
@Mapper(componentModel = "spring")
public interface PalkiDispatchMapper extends EntityMapper<PalkiDispatchDTO, PalkiDispatch> {
    @Mapping(target = "booking", source = "booking", qualifiedByName = "bookingReferenceNo")
    PalkiDispatchDTO toDto(PalkiDispatch s);

    @Named("bookingReferenceNo")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "referenceNo", source = "referenceNo")
    BookingDTO toDtoBookingReferenceNo(Booking booking);
}
