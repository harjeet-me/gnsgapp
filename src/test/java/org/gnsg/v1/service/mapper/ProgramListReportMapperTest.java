package org.gnsg.v1.service.mapper;

import static org.gnsg.v1.domain.ProgramListReportAsserts.*;
import static org.gnsg.v1.domain.ProgramListReportTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ProgramListReportMapperTest {

    private ProgramListReportMapper programListReportMapper;

    @BeforeEach
    void setUp() {
        programListReportMapper = new ProgramListReportMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getProgramListReportSample1();
        var actual = programListReportMapper.toEntity(programListReportMapper.toDto(expected));
        assertProgramListReportAllPropertiesEquals(expected, actual);
    }
}
