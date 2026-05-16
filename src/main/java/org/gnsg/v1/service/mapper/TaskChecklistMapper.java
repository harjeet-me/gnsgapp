package org.gnsg.v1.service.mapper;

import org.gnsg.v1.domain.TaskChecklist;
import org.gnsg.v1.service.dto.TaskChecklistDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link TaskChecklist} and its DTO {@link TaskChecklistDTO}.
 */
@Mapper(componentModel = "spring")
public interface TaskChecklistMapper extends EntityMapper<TaskChecklistDTO, TaskChecklist> {}
