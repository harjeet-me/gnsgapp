package org.gnsg.v1.service.mapper;

import org.gnsg.v1.domain.ActivityLog;
import org.gnsg.v1.service.dto.ActivityLogDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link ActivityLog} and its DTO {@link ActivityLogDTO}.
 */
@Mapper(componentModel = "spring")
public interface ActivityLogMapper extends EntityMapper<ActivityLogDTO, ActivityLog> {}
