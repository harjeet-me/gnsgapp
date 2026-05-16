package org.gnsg.v1.service.mapper;

import org.gnsg.v1.domain.ProgramDefinition;
import org.gnsg.v1.service.dto.ProgramDefinitionDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link ProgramDefinition} and its DTO {@link ProgramDefinitionDTO}.
 */
@Mapper(componentModel = "spring")
public interface ProgramDefinitionMapper extends EntityMapper<ProgramDefinitionDTO, ProgramDefinition> {}
