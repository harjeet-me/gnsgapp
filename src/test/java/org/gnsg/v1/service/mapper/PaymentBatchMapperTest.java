package org.gnsg.v1.service.mapper;

import static org.gnsg.v1.domain.PaymentBatchAsserts.*;
import static org.gnsg.v1.domain.PaymentBatchTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PaymentBatchMapperTest {

    private PaymentBatchMapper paymentBatchMapper;

    @BeforeEach
    void setUp() {
        paymentBatchMapper = new PaymentBatchMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getPaymentBatchSample1();
        var actual = paymentBatchMapper.toEntity(paymentBatchMapper.toDto(expected));
        assertPaymentBatchAllPropertiesEquals(expected, actual);
    }
}
