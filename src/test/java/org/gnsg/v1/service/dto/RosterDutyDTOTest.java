package org.gnsg.v1.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import org.gnsg.v1.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class RosterDutyDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(RosterDutyDTO.class);
        RosterDutyDTO rosterDutyDTO1 = new RosterDutyDTO();
        rosterDutyDTO1.setId(1L);
        RosterDutyDTO rosterDutyDTO2 = new RosterDutyDTO();
        assertThat(rosterDutyDTO1).isNotEqualTo(rosterDutyDTO2);
        rosterDutyDTO2.setId(rosterDutyDTO1.getId());
        assertThat(rosterDutyDTO1).isEqualTo(rosterDutyDTO2);
        rosterDutyDTO2.setId(2L);
        assertThat(rosterDutyDTO1).isNotEqualTo(rosterDutyDTO2);
        rosterDutyDTO1.setId(null);
        assertThat(rosterDutyDTO1).isNotEqualTo(rosterDutyDTO2);
    }
}
