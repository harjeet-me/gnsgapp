package org.gnsg.v1.service.mapper;

import org.gnsg.v1.domain.Booking;
import org.gnsg.v1.domain.GranthiSingh;
import org.gnsg.v1.domain.Location;
import org.gnsg.v1.domain.ProgramDefinition;
import org.gnsg.v1.service.dto.BookingDTO;
import org.gnsg.v1.service.dto.GranthiSinghDTO;
import org.gnsg.v1.service.dto.LocationDTO;
import org.gnsg.v1.service.dto.ProgramDefinitionDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link Booking} and its DTO {@link BookingDTO}.
 */
@Mapper(componentModel = "spring")
public interface BookingMapper extends EntityMapper<BookingDTO, Booking> {
    @Mapping(target = "programDefinition", source = "programDefinition", qualifiedByName = "programDefinitionNameEnglish")
    @Mapping(target = "location", source = "location", qualifiedByName = "locationName")
    @Mapping(target = "assignedGranthi", source = "assignedGranthi", qualifiedByName = "granthiSinghFullName")
    BookingDTO toDto(Booking s);

    @Named("programDefinitionNameEnglish")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "nameEnglish", source = "nameEnglish")
    ProgramDefinitionDTO toDtoProgramDefinitionNameEnglish(ProgramDefinition programDefinition);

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
