package org.gnsg.v1.service.mapper;

import org.gnsg.v1.domain.MessageLog;
import org.gnsg.v1.service.dto.MessageLogDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link MessageLog} and its DTO {@link MessageLogDTO}.
 */
@Mapper(componentModel = "spring")
public interface MessageLogMapper extends EntityMapper<MessageLogDTO, MessageLog> {}
