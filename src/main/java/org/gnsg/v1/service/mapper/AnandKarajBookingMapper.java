package org.gnsg.v1.service.mapper;

import org.gnsg.v1.domain.AnandKarajBooking;
import org.gnsg.v1.domain.GranthiSingh;
import org.gnsg.v1.domain.Location;
import org.gnsg.v1.service.dto.AnandKarajBookingDTO;
import org.gnsg.v1.service.dto.GranthiSinghDTO;
import org.gnsg.v1.service.dto.LocationDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link AnandKarajBooking} and its DTO {@link AnandKarajBookingDTO}.
 */
@Mapper(componentModel = "spring")
public interface AnandKarajBookingMapper extends EntityMapper<AnandKarajBookingDTO, AnandKarajBooking> {
    @Mapping(target = "location", source = "location", qualifiedByName = "locationName")
    @Mapping(target = "assignedGranthi", source = "assignedGranthi", qualifiedByName = "granthiSinghFullName")
    AnandKarajBookingDTO toDto(AnandKarajBooking s);

    @Named("locationName")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "name", source = "name")
    LocationDTO toDtoLocationName(Location location);

    @Named("granthiSinghFullName")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "fullName", source = "fullName")
    GranthiSinghDTO toDtoGranthiSinghFullName(GranthiSingh granthiSingh);
}
