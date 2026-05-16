package org.gnsg.v1.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.gnsg.v1.domain.ReportSnapshotTestSamples.*;

import org.gnsg.v1.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class ReportSnapshotTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(ReportSnapshot.class);
        ReportSnapshot reportSnapshot1 = getReportSnapshotSample1();
        ReportSnapshot reportSnapshot2 = new ReportSnapshot();
        assertThat(reportSnapshot1).isNotEqualTo(reportSnapshot2);

        reportSnapshot2.setId(reportSnapshot1.getId());
        assertThat(reportSnapshot1).isEqualTo(reportSnapshot2);

        reportSnapshot2 = getReportSnapshotSample2();
        assertThat(reportSnapshot1).isNotEqualTo(reportSnapshot2);
    }
}
