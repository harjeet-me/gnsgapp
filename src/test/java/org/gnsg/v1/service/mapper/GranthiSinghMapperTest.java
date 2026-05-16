package org.gnsg.v1.service.mapper;

import static org.gnsg.v1.domain.GranthiSinghAsserts.*;
import static org.gnsg.v1.domain.GranthiSinghTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class GranthiSinghMapperTest {

    private GranthiSinghMapper granthiSinghMapper;

    @BeforeEach
    void setUp() {
        granthiSinghMapper = new GranthiSinghMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getGranthiSinghSample1();
        var actual = granthiSinghMapper.toEntity(granthiSinghMapper.toDto(expected));
        assertGranthiSinghAllPropertiesEquals(expected, actual);
    }
}
