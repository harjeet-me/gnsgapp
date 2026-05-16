package org.gnsg.v1.service.mapper;

import org.gnsg.v1.domain.CalendarViewSetting;
import org.gnsg.v1.service.dto.CalendarViewSettingDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link CalendarViewSetting} and its DTO {@link CalendarViewSettingDTO}.
 */
@Mapper(componentModel = "spring")
public interface CalendarViewSettingMapper extends EntityMapper<CalendarViewSettingDTO, CalendarViewSetting> {}
