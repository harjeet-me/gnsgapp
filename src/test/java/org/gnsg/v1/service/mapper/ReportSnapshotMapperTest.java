package org.gnsg.v1.service.mapper;

import static org.gnsg.v1.domain.ReportSnapshotAsserts.*;
import static org.gnsg.v1.domain.ReportSnapshotTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ReportSnapshotMapperTest {

    private ReportSnapshotMapper reportSnapshotMapper;

    @BeforeEach
    void setUp() {
        reportSnapshotMapper = new ReportSnapshotMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getReportSnapshotSample1();
        var actual = reportSnapshotMapper.toEntity(reportSnapshotMapper.toDto(expected));
        assertReportSnapshotAllPropertiesEquals(expected, actual);
    }
}
