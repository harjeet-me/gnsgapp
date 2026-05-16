package org.gnsg.v1.service.mapper;

import org.gnsg.v1.domain.MediaArchive;
import org.gnsg.v1.service.dto.MediaArchiveDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link MediaArchive} and its DTO {@link MediaArchiveDTO}.
 */
@Mapper(componentModel = "spring")
public interface MediaArchiveMapper extends EntityMapper<MediaArchiveDTO, MediaArchive> {}
