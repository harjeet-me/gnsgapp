package org.gnsg.v1.service.mapper;

import org.gnsg.v1.domain.Location;
import org.gnsg.v1.domain.ProgramDefinition;
import org.gnsg.v1.domain.RecurringProgram;
import org.gnsg.v1.service.dto.LocationDTO;
import org.gnsg.v1.service.dto.ProgramDefinitionDTO;
import org.gnsg.v1.service.dto.RecurringProgramDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link RecurringProgram} and its DTO {@link RecurringProgramDTO}.
 */
@Mapper(componentModel = "spring")
public interface RecurringProgramMapper extends EntityMapper<RecurringProgramDTO, RecurringProgram> {
    @Mapping(target = "programDefinition", source = "programDefinition", qualifiedByName = "programDefinitionNameEnglish")
    @Mapping(target = "location", source = "location", qualifiedByName = "locationName")
    RecurringProgramDTO toDto(RecurringProgram s);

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
}
