package org.gnsg.v1.service.mapper;

import static org.gnsg.v1.domain.GranthiPortalPreferenceAsserts.*;
import static org.gnsg.v1.domain.GranthiPortalPreferenceTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class GranthiPortalPreferenceMapperTest {

    private GranthiPortalPreferenceMapper granthiPortalPreferenceMapper;

    @BeforeEach
    void setUp() {
        granthiPortalPreferenceMapper = new GranthiPortalPreferenceMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getGranthiPortalPreferenceSample1();
        var actual = granthiPortalPreferenceMapper.toEntity(granthiPortalPreferenceMapper.toDto(expected));
        assertGranthiPortalPreferenceAllPropertiesEquals(expected, actual);
    }
}
