package org.gnsg.v1.service.mapper;

import static org.gnsg.v1.domain.MediaArchiveAsserts.*;
import static org.gnsg.v1.domain.MediaArchiveTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MediaArchiveMapperTest {

    private MediaArchiveMapper mediaArchiveMapper;

    @BeforeEach
    void setUp() {
        mediaArchiveMapper = new MediaArchiveMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getMediaArchiveSample1();
        var actual = mediaArchiveMapper.toEntity(mediaArchiveMapper.toDto(expected));
        assertMediaArchiveAllPropertiesEquals(expected, actual);
    }
}
