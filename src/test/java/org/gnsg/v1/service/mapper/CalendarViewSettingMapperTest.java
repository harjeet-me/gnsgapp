package org.gnsg.v1.service.mapper;

import static org.gnsg.v1.domain.CalendarViewSettingAsserts.*;
import static org.gnsg.v1.domain.CalendarViewSettingTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class CalendarViewSettingMapperTest {

    private CalendarViewSettingMapper calendarViewSettingMapper;

    @BeforeEach
    void setUp() {
        calendarViewSettingMapper = new CalendarViewSettingMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getCalendarViewSettingSample1();
        var actual = calendarViewSettingMapper.toEntity(calendarViewSettingMapper.toDto(expected));
        assertCalendarViewSettingAllPropertiesEquals(expected, actual);
    }
}
