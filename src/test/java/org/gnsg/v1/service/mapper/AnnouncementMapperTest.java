package org.gnsg.v1.service.mapper;

import static org.gnsg.v1.domain.AnnouncementAsserts.*;
import static org.gnsg.v1.domain.AnnouncementTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class AnnouncementMapperTest {

    private AnnouncementMapper announcementMapper;

    @BeforeEach
    void setUp() {
        announcementMapper = new AnnouncementMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getAnnouncementSample1();
        var actual = announcementMapper.toEntity(announcementMapper.toDto(expected));
        assertAnnouncementAllPropertiesEquals(expected, actual);
    }
}
