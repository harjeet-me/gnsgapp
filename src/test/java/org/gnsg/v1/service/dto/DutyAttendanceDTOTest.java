package org.gnsg.v1.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import org.gnsg.v1.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class DutyAttendanceDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(DutyAttendanceDTO.class);
        DutyAttendanceDTO dutyAttendanceDTO1 = new DutyAttendanceDTO();
        dutyAttendanceDTO1.setId(1L);
        DutyAttendanceDTO dutyAttendanceDTO2 = new DutyAttendanceDTO();
        assertThat(dutyAttendanceDTO1).isNotEqualTo(dutyAttendanceDTO2);
        dutyAttendanceDTO2.setId(dutyAttendanceDTO1.getId());
        assertThat(dutyAttendanceDTO1).isEqualTo(dutyAttendanceDTO2);
        dutyAttendanceDTO2.setId(2L);
        assertThat(dutyAttendanceDTO1).isNotEqualTo(dutyAttendanceDTO2);
        dutyAttendanceDTO1.setId(null);
        assertThat(dutyAttendanceDTO1).isNotEqualTo(dutyAttendanceDTO2);
    }
}
