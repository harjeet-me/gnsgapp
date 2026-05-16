package org.gnsg.v1.service.mapper;

import org.gnsg.v1.domain.GranthiSingh;
import org.gnsg.v1.service.dto.GranthiSinghDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link GranthiSingh} and its DTO {@link GranthiSinghDTO}.
 */
@Mapper(componentModel = "spring")
public interface GranthiSinghMapper extends EntityMapper<GranthiSinghDTO, GranthiSingh> {}
