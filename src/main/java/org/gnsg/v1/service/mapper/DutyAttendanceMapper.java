package org.gnsg.v1.service.mapper;

import org.gnsg.v1.domain.DutyAttendance;
import org.gnsg.v1.domain.GranthiSingh;
import org.gnsg.v1.domain.RosterDuty;
import org.gnsg.v1.service.dto.DutyAttendanceDTO;
import org.gnsg.v1.service.dto.GranthiSinghDTO;
import org.gnsg.v1.service.dto.RosterDutyDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link DutyAttendance} and its DTO {@link DutyAttendanceDTO}.
 */
@Mapper(componentModel = "spring")
public interface DutyAttendanceMapper extends EntityMapper<DutyAttendanceDTO, DutyAttendance> {
    @Mapping(target = "rosterDuty", source = "rosterDuty", qualifiedByName = "rosterDutyId")
    @Mapping(target = "granthi", source = "granthi", qualifiedByName = "granthiSinghFullName")
    DutyAttendanceDTO toDto(DutyAttendance s);

    @Named("rosterDutyId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    RosterDutyDTO toDtoRosterDutyId(RosterDuty rosterDuty);

    @Named("granthiSinghFullName")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "fullName", source = "fullName")
    GranthiSinghDTO toDtoGranthiSinghFullName(GranthiSingh granthiSingh);
}
