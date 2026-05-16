package org.gnsg.v1.service.mapper;

import static org.gnsg.v1.domain.RecurringProgramAsserts.*;
import static org.gnsg.v1.domain.RecurringProgramTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class RecurringProgramMapperTest {

    private RecurringProgramMapper recurringProgramMapper;

    @BeforeEach
    void setUp() {
        recurringProgramMapper = new RecurringProgramMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getRecurringProgramSample1();
        var actual = recurringProgramMapper.toEntity(recurringProgramMapper.toDto(expected));
        assertRecurringProgramAllPropertiesEquals(expected, actual);
    }
}
