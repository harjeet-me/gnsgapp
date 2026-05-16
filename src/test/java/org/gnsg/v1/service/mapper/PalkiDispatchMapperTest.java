package org.gnsg.v1.service.mapper;

import static org.gnsg.v1.domain.PalkiDispatchAsserts.*;
import static org.gnsg.v1.domain.PalkiDispatchTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PalkiDispatchMapperTest {

    private PalkiDispatchMapper palkiDispatchMapper;

    @BeforeEach
    void setUp() {
        palkiDispatchMapper = new PalkiDispatchMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getPalkiDispatchSample1();
        var actual = palkiDispatchMapper.toEntity(palkiDispatchMapper.toDto(expected));
        assertPalkiDispatchAllPropertiesEquals(expected, actual);
    }
}
