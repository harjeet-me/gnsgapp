package org.gnsg.v1.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.gnsg.v1.domain.MessageLogTestSamples.*;

import org.gnsg.v1.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class MessageLogTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(MessageLog.class);
        MessageLog messageLog1 = getMessageLogSample1();
        MessageLog messageLog2 = new MessageLog();
        assertThat(messageLog1).isNotEqualTo(messageLog2);

        messageLog2.setId(messageLog1.getId());
        assertThat(messageLog1).isEqualTo(messageLog2);

        messageLog2 = getMessageLogSample2();
        assertThat(messageLog1).isNotEqualTo(messageLog2);
    }
}
