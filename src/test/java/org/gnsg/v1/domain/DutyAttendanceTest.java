package org.gnsg.v1.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.gnsg.v1.domain.DutyAttendanceTestSamples.*;
import static org.gnsg.v1.domain.GranthiSinghTestSamples.*;
import static org.gnsg.v1.domain.RosterDutyTestSamples.*;

import org.gnsg.v1.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class DutyAttendanceTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(DutyAttendance.class);
        DutyAttendance dutyAttendance1 = getDutyAttendanceSample1();
        DutyAttendance dutyAttendance2 = new DutyAttendance();
        assertThat(dutyAttendance1).isNotEqualTo(dutyAttendance2);

        dutyAttendance2.setId(dutyAttendance1.getId());
        assertThat(dutyAttendance1).isEqualTo(dutyAttendance2);

        dutyAttendance2 = getDutyAttendanceSample2();
        assertThat(dutyAttendance1).isNotEqualTo(dutyAttendance2);
    }

    @Test
    void rosterDutyTest() {
        DutyAttendance dutyAttendance = getDutyAttendanceRandomSampleGenerator();
        RosterDuty rosterDutyBack = getRosterDutyRandomSampleGenerator();

        dutyAttendance.setRosterDuty(rosterDutyBack);
        assertThat(dutyAttendance.getRosterDuty()).isEqualTo(rosterDutyBack);

        dutyAttendance.rosterDuty(null);
        assertThat(dutyAttendance.getRosterDuty()).isNull();
    }

    @Test
    void granthiTest() {
        DutyAttendance dutyAttendance = getDutyAttendanceRandomSampleGenerator();
        GranthiSingh granthiSinghBack = getGranthiSinghRandomSampleGenerator();

        dutyAttendance.setGranthi(granthiSinghBack);
        assertThat(dutyAttendance.getGranthi()).isEqualTo(granthiSinghBack);

        dutyAttendance.granthi(null);
        assertThat(dutyAttendance.getGranthi()).isNull();
    }
}
