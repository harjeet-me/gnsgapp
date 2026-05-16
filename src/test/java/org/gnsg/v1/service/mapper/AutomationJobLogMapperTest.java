package org.gnsg.v1.service.mapper;

import static org.gnsg.v1.domain.AutomationJobLogAsserts.*;
import static org.gnsg.v1.domain.AutomationJobLogTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class AutomationJobLogMapperTest {

    private AutomationJobLogMapper automationJobLogMapper;

    @BeforeEach
    void setUp() {
        automationJobLogMapper = new AutomationJobLogMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getAutomationJobLogSample1();
        var actual = automationJobLogMapper.toEntity(automationJobLogMapper.toDto(expected));
        assertAutomationJobLogAllPropertiesEquals(expected, actual);
    }
}
