package org.gnsg.v1.service.mapper;

import org.gnsg.v1.domain.GranthiPortalPreference;
import org.gnsg.v1.domain.GranthiSingh;
import org.gnsg.v1.service.dto.GranthiPortalPreferenceDTO;
import org.gnsg.v1.service.dto.GranthiSinghDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link GranthiPortalPreference} and its DTO {@link GranthiPortalPreferenceDTO}.
 */
@Mapper(componentModel = "spring")
public interface GranthiPortalPreferenceMapper extends EntityMapper<GranthiPortalPreferenceDTO, GranthiPortalPreference> {
    @Mapping(target = "granthi", source = "granthi", qualifiedByName = "granthiSinghFullName")
    GranthiPortalPreferenceDTO toDto(GranthiPortalPreference s);

    @Named("granthiSinghFullName")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "fullName", source = "fullName")
    GranthiSinghDTO toDtoGranthiSinghFullName(GranthiSingh granthiSingh);
}
