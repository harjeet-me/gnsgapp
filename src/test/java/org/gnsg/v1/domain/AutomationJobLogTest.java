package org.gnsg.v1.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.gnsg.v1.domain.AutomationJobLogTestSamples.*;

import org.gnsg.v1.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class AutomationJobLogTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(AutomationJobLog.class);
        AutomationJobLog automationJobLog1 = getAutomationJobLogSample1();
        AutomationJobLog automationJobLog2 = new AutomationJobLog();
        assertThat(automationJobLog1).isNotEqualTo(automationJobLog2);

        automationJobLog2.setId(automationJobLog1.getId());
        assertThat(automationJobLog1).isEqualTo(automationJobLog2);

        automationJobLog2 = getAutomationJobLogSample2();
        assertThat(automationJobLog1).isNotEqualTo(automationJobLog2);
    }
}
