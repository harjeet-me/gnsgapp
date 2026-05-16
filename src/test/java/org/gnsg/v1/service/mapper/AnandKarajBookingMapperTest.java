package org.gnsg.v1.service.mapper;

import static org.gnsg.v1.domain.AnandKarajBookingAsserts.*;
import static org.gnsg.v1.domain.AnandKarajBookingTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class AnandKarajBookingMapperTest {

    private AnandKarajBookingMapper anandKarajBookingMapper;

    @BeforeEach
    void setUp() {
        anandKarajBookingMapper = new AnandKarajBookingMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getAnandKarajBookingSample1();
        var actual = anandKarajBookingMapper.toEntity(anandKarajBookingMapper.toDto(expected));
        assertAnandKarajBookingAllPropertiesEquals(expected, actual);
    }
}
