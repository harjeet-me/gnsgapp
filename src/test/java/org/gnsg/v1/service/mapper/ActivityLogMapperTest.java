package org.gnsg.v1.service.mapper;

import static org.gnsg.v1.domain.ActivityLogAsserts.*;
import static org.gnsg.v1.domain.ActivityLogTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ActivityLogMapperTest {

    private ActivityLogMapper activityLogMapper;

    @BeforeEach
    void setUp() {
        activityLogMapper = new ActivityLogMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getActivityLogSample1();
        var actual = activityLogMapper.toEntity(activityLogMapper.toDto(expected));
        assertActivityLogAllPropertiesEquals(expected, actual);
    }
}
