package org.gnsg.v1.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.gnsg.v1.domain.AuditEventTestSamples.*;

import org.gnsg.v1.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class AuditEventTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(AuditEvent.class);
        AuditEvent auditEvent1 = getAuditEventSample1();
        AuditEvent auditEvent2 = new AuditEvent();
        assertThat(auditEvent1).isNotEqualTo(auditEvent2);

        auditEvent2.setId(auditEvent1.getId());
        assertThat(auditEvent1).isEqualTo(auditEvent2);

        auditEvent2 = getAuditEventSample2();
        assertThat(auditEvent1).isNotEqualTo(auditEvent2);
    }
}
