package org.gnsg.v1.service.mapper;

import static org.gnsg.v1.domain.DutyAttendanceAsserts.*;
import static org.gnsg.v1.domain.DutyAttendanceTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class DutyAttendanceMapperTest {

    private DutyAttendanceMapper dutyAttendanceMapper;

    @BeforeEach
    void setUp() {
        dutyAttendanceMapper = new DutyAttendanceMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getDutyAttendanceSample1();
        var actual = dutyAttendanceMapper.toEntity(dutyAttendanceMapper.toDto(expected));
        assertDutyAttendanceAllPropertiesEquals(expected, actual);
    }
}
