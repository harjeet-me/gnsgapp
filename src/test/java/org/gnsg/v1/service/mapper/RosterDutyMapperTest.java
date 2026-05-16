package org.gnsg.v1.service.mapper;

import static org.gnsg.v1.domain.RosterDutyAsserts.*;
import static org.gnsg.v1.domain.RosterDutyTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class RosterDutyMapperTest {

    private RosterDutyMapper rosterDutyMapper;

    @BeforeEach
    void setUp() {
        rosterDutyMapper = new RosterDutyMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getRosterDutySample1();
        var actual = rosterDutyMapper.toEntity(rosterDutyMapper.toDto(expected));
        assertRosterDutyAllPropertiesEquals(expected, actual);
    }
}
