package org.gnsg.v1.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.gnsg.v1.domain.PaymentBatchTestSamples.*;

import org.gnsg.v1.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class PaymentBatchTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(PaymentBatch.class);
        PaymentBatch paymentBatch1 = getPaymentBatchSample1();
        PaymentBatch paymentBatch2 = new PaymentBatch();
        assertThat(paymentBatch1).isNotEqualTo(paymentBatch2);

        paymentBatch2.setId(paymentBatch1.getId());
        assertThat(paymentBatch1).isEqualTo(paymentBatch2);

        paymentBatch2 = getPaymentBatchSample2();
        assertThat(paymentBatch1).isNotEqualTo(paymentBatch2);
    }
}
