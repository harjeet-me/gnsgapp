package org.gnsg.v1.service.mapper;

import static org.gnsg.v1.domain.CalendarEventAsserts.*;
import static org.gnsg.v1.domain.CalendarEventTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class CalendarEventMapperTest {

    private CalendarEventMapper calendarEventMapper;

    @BeforeEach
    void setUp() {
        calendarEventMapper = new CalendarEventMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getCalendarEventSample1();
        var actual = calendarEventMapper.toEntity(calendarEventMapper.toDto(expected));
        assertCalendarEventAllPropertiesEquals(expected, actual);
    }
}
