package org.gnsg.v1.service.mapper;

import static org.gnsg.v1.domain.ProgramDefinitionAsserts.*;
import static org.gnsg.v1.domain.ProgramDefinitionTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ProgramDefinitionMapperTest {

    private ProgramDefinitionMapper programDefinitionMapper;

    @BeforeEach
    void setUp() {
        programDefinitionMapper = new ProgramDefinitionMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getProgramDefinitionSample1();
        var actual = programDefinitionMapper.toEntity(programDefinitionMapper.toDto(expected));
        assertProgramDefinitionAllPropertiesEquals(expected, actual);
    }
}
