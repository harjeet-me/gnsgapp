package org.gnsg.v1.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import org.gnsg.v1.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class MessageLogDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(MessageLogDTO.class);
        MessageLogDTO messageLogDTO1 = new MessageLogDTO();
        messageLogDTO1.setId(1L);
        MessageLogDTO messageLogDTO2 = new MessageLogDTO();
        assertThat(messageLogDTO1).isNotEqualTo(messageLogDTO2);
        messageLogDTO2.setId(messageLogDTO1.getId());
        assertThat(messageLogDTO1).isEqualTo(messageLogDTO2);
        messageLogDTO2.setId(2L);
        assertThat(messageLogDTO1).isNotEqualTo(messageLogDTO2);
        messageLogDTO1.setId(null);
        assertThat(messageLogDTO1).isNotEqualTo(messageLogDTO2);
    }
}
