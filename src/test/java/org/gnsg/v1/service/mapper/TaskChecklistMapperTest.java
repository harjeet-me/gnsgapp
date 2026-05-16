package org.gnsg.v1.service.mapper;

import static org.gnsg.v1.domain.TaskChecklistAsserts.*;
import static org.gnsg.v1.domain.TaskChecklistTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class TaskChecklistMapperTest {

    private TaskChecklistMapper taskChecklistMapper;

    @BeforeEach
    void setUp() {
        taskChecklistMapper = new TaskChecklistMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getTaskChecklistSample1();
        var actual = taskChecklistMapper.toEntity(taskChecklistMapper.toDto(expected));
        assertTaskChecklistAllPropertiesEquals(expected, actual);
    }
}
