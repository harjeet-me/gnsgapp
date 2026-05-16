package org.gnsg.v1.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.gnsg.v1.domain.ProgramListReportTestSamples.*;

import org.gnsg.v1.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class ProgramListReportTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(ProgramListReport.class);
        ProgramListReport programListReport1 = getProgramListReportSample1();
        ProgramListReport programListReport2 = new ProgramListReport();
        assertThat(programListReport1).isNotEqualTo(programListReport2);

        programListReport2.setId(programListReport1.getId());
        assertThat(programListReport1).isEqualTo(programListReport2);

        programListReport2 = getProgramListReportSample2();
        assertThat(programListReport1).isNotEqualTo(programListReport2);
    }
}
