package org.gnsg.v1.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import org.gnsg.v1.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class RecurringProgramDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(RecurringProgramDTO.class);
        RecurringProgramDTO recurringProgramDTO1 = new RecurringProgramDTO();
        recurringProgramDTO1.setId(1L);
        RecurringProgramDTO recurringProgramDTO2 = new RecurringProgramDTO();
        assertThat(recurringProgramDTO1).isNotEqualTo(recurringProgramDTO2);
        recurringProgramDTO2.setId(recurringProgramDTO1.getId());
        assertThat(recurringProgramDTO1).isEqualTo(recurringProgramDTO2);
        recurringProgramDTO2.setId(2L);
        assertThat(recurringProgramDTO1).isNotEqualTo(recurringProgramDTO2);
        recurringProgramDTO1.setId(null);
        assertThat(recurringProgramDTO1).isNotEqualTo(recurringProgramDTO2);
    }
}
