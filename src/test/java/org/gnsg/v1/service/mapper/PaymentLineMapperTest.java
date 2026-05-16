package org.gnsg.v1.service.mapper;

import static org.gnsg.v1.domain.PaymentLineAsserts.*;
import static org.gnsg.v1.domain.PaymentLineTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PaymentLineMapperTest {

    private PaymentLineMapper paymentLineMapper;

    @BeforeEach
    void setUp() {
        paymentLineMapper = new PaymentLineMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getPaymentLineSample1();
        var actual = paymentLineMapper.toEntity(paymentLineMapper.toDto(expected));
        assertPaymentLineAllPropertiesEquals(expected, actual);
    }
}
