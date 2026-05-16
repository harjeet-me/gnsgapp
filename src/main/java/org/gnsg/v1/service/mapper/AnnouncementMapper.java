package org.gnsg.v1.service.mapper;

import org.gnsg.v1.domain.Announcement;
import org.gnsg.v1.service.dto.AnnouncementDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link Announcement} and its DTO {@link AnnouncementDTO}.
 */
@Mapper(componentModel = "spring")
public interface AnnouncementMapper extends EntityMapper<AnnouncementDTO, Announcement> {}
