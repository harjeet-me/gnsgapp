package org.gnsg.v1.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.gnsg.v1.domain.GranthiSinghTestSamples.*;
import static org.gnsg.v1.domain.PaymentBatchTestSamples.*;
import static org.gnsg.v1.domain.PaymentLineTestSamples.*;
import static org.gnsg.v1.domain.RosterDutyTestSamples.*;

import org.gnsg.v1.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class PaymentLineTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(PaymentLine.class);
        PaymentLine paymentLine1 = getPaymentLineSample1();
        PaymentLine paymentLine2 = new PaymentLine();
        assertThat(paymentLine1).isNotEqualTo(paymentLine2);

        paymentLine2.setId(paymentLine1.getId());
        assertThat(paymentLine1).isEqualTo(paymentLine2);

        paymentLine2 = getPaymentLineSample2();
        assertThat(paymentLine1).isNotEqualTo(paymentLine2);
    }

    @Test
    void paymentBatchTest() {
        PaymentLine paymentLine = getPaymentLineRandomSampleGenerator();
        PaymentBatch paymentBatchBack = getPaymentBatchRandomSampleGenerator();

        paymentLine.setPaymentBatch(paymentBatchBack);
        assertThat(paymentLine.getPaymentBatch()).isEqualTo(paymentBatchBack);

        paymentLine.paymentBatch(null);
        assertThat(paymentLine.getPaymentBatch()).isNull();
    }

    @Test
    void granthiTest() {
        PaymentLine paymentLine = getPaymentLineRandomSampleGenerator();
        GranthiSingh granthiSinghBack = getGranthiSinghRandomSampleGenerator();

        paymentLine.setGranthi(granthiSinghBack);
        assertThat(paymentLine.getGranthi()).isEqualTo(granthiSinghBack);

        paymentLine.granthi(null);
        assertThat(paymentLine.getGranthi()).isNull();
    }

    @Test
    void rosterDutyTest() {
        PaymentLine paymentLine = getPaymentLineRandomSampleGenerator();
        RosterDuty rosterDutyBack = getRosterDutyRandomSampleGenerator();

        paymentLine.setRosterDuty(rosterDutyBack);
        assertThat(paymentLine.getRosterDuty()).isEqualTo(rosterDutyBack);

        paymentLine.rosterDuty(null);
        assertThat(paymentLine.getRosterDuty()).isNull();
    }
}
