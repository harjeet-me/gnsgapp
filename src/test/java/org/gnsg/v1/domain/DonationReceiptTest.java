package org.gnsg.v1.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.gnsg.v1.domain.DonationReceiptTestSamples.*;

import org.gnsg.v1.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class DonationReceiptTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(DonationReceipt.class);
        DonationReceipt donationReceipt1 = getDonationReceiptSample1();
        DonationReceipt donationReceipt2 = new DonationReceipt();
        assertThat(donationReceipt1).isNotEqualTo(donationReceipt2);

        donationReceipt2.setId(donationReceipt1.getId());
        assertThat(donationReceipt1).isEqualTo(donationReceipt2);

        donationReceipt2 = getDonationReceiptSample2();
        assertThat(donationReceipt1).isNotEqualTo(donationReceipt2);
    }
}
