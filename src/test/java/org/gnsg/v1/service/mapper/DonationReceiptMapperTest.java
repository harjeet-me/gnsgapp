package org.gnsg.v1.service.mapper;

import static org.gnsg.v1.domain.DonationReceiptAsserts.*;
import static org.gnsg.v1.domain.DonationReceiptTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class DonationReceiptMapperTest {

    private DonationReceiptMapper donationReceiptMapper;

    @BeforeEach
    void setUp() {
        donationReceiptMapper = new DonationReceiptMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getDonationReceiptSample1();
        var actual = donationReceiptMapper.toEntity(donationReceiptMapper.toDto(expected));
        assertDonationReceiptAllPropertiesEquals(expected, actual);
    }
}
