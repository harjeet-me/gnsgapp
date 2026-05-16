package org.gnsg.v1.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import org.gnsg.v1.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class DonationReceiptDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(DonationReceiptDTO.class);
        DonationReceiptDTO donationReceiptDTO1 = new DonationReceiptDTO();
        donationReceiptDTO1.setId(1L);
        DonationReceiptDTO donationReceiptDTO2 = new DonationReceiptDTO();
        assertThat(donationReceiptDTO1).isNotEqualTo(donationReceiptDTO2);
        donationReceiptDTO2.setId(donationReceiptDTO1.getId());
        assertThat(donationReceiptDTO1).isEqualTo(donationReceiptDTO2);
        donationReceiptDTO2.setId(2L);
        assertThat(donationReceiptDTO1).isNotEqualTo(donationReceiptDTO2);
        donationReceiptDTO1.setId(null);
        assertThat(donationReceiptDTO1).isNotEqualTo(donationReceiptDTO2);
    }
}
