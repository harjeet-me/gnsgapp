package org.gnsg.v1.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import org.gnsg.v1.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class VolunteerDutyDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(VolunteerDutyDTO.class);
        VolunteerDutyDTO volunteerDutyDTO1 = new VolunteerDutyDTO();
        volunteerDutyDTO1.setId(1L);
        VolunteerDutyDTO volunteerDutyDTO2 = new VolunteerDutyDTO();
        assertThat(volunteerDutyDTO1).isNotEqualTo(volunteerDutyDTO2);
        volunteerDutyDTO2.setId(volunteerDutyDTO1.getId());
        assertThat(volunteerDutyDTO1).isEqualTo(volunteerDutyDTO2);
        volunteerDutyDTO2.setId(2L);
        assertThat(volunteerDutyDTO1).isNotEqualTo(volunteerDutyDTO2);
        volunteerDutyDTO1.setId(null);
        assertThat(volunteerDutyDTO1).isNotEqualTo(volunteerDutyDTO2);
    }
}
