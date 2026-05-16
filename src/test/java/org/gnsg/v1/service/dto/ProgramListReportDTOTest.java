package org.gnsg.v1.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import org.gnsg.v1.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class ProgramListReportDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(ProgramListReportDTO.class);
        ProgramListReportDTO programListReportDTO1 = new ProgramListReportDTO();
        programListReportDTO1.setId(1L);
        ProgramListReportDTO programListReportDTO2 = new ProgramListReportDTO();
        assertThat(programListReportDTO1).isNotEqualTo(programListReportDTO2);
        programListReportDTO2.setId(programListReportDTO1.getId());
        assertThat(programListReportDTO1).isEqualTo(programListReportDTO2);
        programListReportDTO2.setId(2L);
        assertThat(programListReportDTO1).isNotEqualTo(programListReportDTO2);
        programListReportDTO1.setId(null);
        assertThat(programListReportDTO1).isNotEqualTo(programListReportDTO2);
    }
}
