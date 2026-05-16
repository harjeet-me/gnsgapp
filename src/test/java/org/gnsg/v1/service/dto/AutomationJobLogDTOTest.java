package org.gnsg.v1.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import org.gnsg.v1.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class AutomationJobLogDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(AutomationJobLogDTO.class);
        AutomationJobLogDTO automationJobLogDTO1 = new AutomationJobLogDTO();
        automationJobLogDTO1.setId(1L);
        AutomationJobLogDTO automationJobLogDTO2 = new AutomationJobLogDTO();
        assertThat(automationJobLogDTO1).isNotEqualTo(automationJobLogDTO2);
        automationJobLogDTO2.setId(automationJobLogDTO1.getId());
        assertThat(automationJobLogDTO1).isEqualTo(automationJobLogDTO2);
        automationJobLogDTO2.setId(2L);
        assertThat(automationJobLogDTO1).isNotEqualTo(automationJobLogDTO2);
        automationJobLogDTO1.setId(null);
        assertThat(automationJobLogDTO1).isNotEqualTo(automationJobLogDTO2);
    }
}
