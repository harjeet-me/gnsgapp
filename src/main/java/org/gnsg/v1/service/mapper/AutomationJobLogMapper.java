package org.gnsg.v1.service.mapper;

import org.gnsg.v1.domain.AutomationJobLog;
import org.gnsg.v1.service.dto.AutomationJobLogDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link AutomationJobLog} and its DTO {@link AutomationJobLogDTO}.
 */
@Mapper(componentModel = "spring")
public interface AutomationJobLogMapper extends EntityMapper<AutomationJobLogDTO, AutomationJobLog> {}
