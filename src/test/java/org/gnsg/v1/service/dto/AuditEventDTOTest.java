package org.gnsg.v1.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import org.gnsg.v1.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class AuditEventDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(AuditEventDTO.class);
        AuditEventDTO auditEventDTO1 = new AuditEventDTO();
        auditEventDTO1.setId(1L);
        AuditEventDTO auditEventDTO2 = new AuditEventDTO();
        assertThat(auditEventDTO1).isNotEqualTo(auditEventDTO2);
        auditEventDTO2.setId(auditEventDTO1.getId());
        assertThat(auditEventDTO1).isEqualTo(auditEventDTO2);
        auditEventDTO2.setId(2L);
        assertThat(auditEventDTO1).isNotEqualTo(auditEventDTO2);
        auditEventDTO1.setId(null);
        assertThat(auditEventDTO1).isNotEqualTo(auditEventDTO2);
    }
}
