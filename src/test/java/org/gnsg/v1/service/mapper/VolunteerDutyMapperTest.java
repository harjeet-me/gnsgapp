package org.gnsg.v1.service.mapper;

import static org.gnsg.v1.domain.VolunteerDutyAsserts.*;
import static org.gnsg.v1.domain.VolunteerDutyTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class VolunteerDutyMapperTest {

    private VolunteerDutyMapper volunteerDutyMapper;

    @BeforeEach
    void setUp() {
        volunteerDutyMapper = new VolunteerDutyMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getVolunteerDutySample1();
        var actual = volunteerDutyMapper.toEntity(volunteerDutyMapper.toDto(expected));
        assertVolunteerDutyAllPropertiesEquals(expected, actual);
    }
}
