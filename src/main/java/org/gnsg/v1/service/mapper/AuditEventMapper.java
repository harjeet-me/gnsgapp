package org.gnsg.v1.service.mapper;

import org.gnsg.v1.domain.AuditEvent;
import org.gnsg.v1.service.dto.AuditEventDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link AuditEvent} and its DTO {@link AuditEventDTO}.
 */
@Mapper(componentModel = "spring")
public interface AuditEventMapper extends EntityMapper<AuditEventDTO, AuditEvent> {}
