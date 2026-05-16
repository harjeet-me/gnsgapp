package org.gnsg.v1.service.mapper;

import static org.gnsg.v1.domain.MessageLogAsserts.*;
import static org.gnsg.v1.domain.MessageLogTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MessageLogMapperTest {

    private MessageLogMapper messageLogMapper;

    @BeforeEach
    void setUp() {
        messageLogMapper = new MessageLogMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getMessageLogSample1();
        var actual = messageLogMapper.toEntity(messageLogMapper.toDto(expected));
        assertMessageLogAllPropertiesEquals(expected, actual);
    }
}
