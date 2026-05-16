package org.gnsg.v1.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import org.gnsg.v1.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class PaymentLineDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(PaymentLineDTO.class);
        PaymentLineDTO paymentLineDTO1 = new PaymentLineDTO();
        paymentLineDTO1.setId(1L);
        PaymentLineDTO paymentLineDTO2 = new PaymentLineDTO();
        assertThat(paymentLineDTO1).isNotEqualTo(paymentLineDTO2);
        paymentLineDTO2.setId(paymentLineDTO1.getId());
        assertThat(paymentLineDTO1).isEqualTo(paymentLineDTO2);
        paymentLineDTO2.setId(2L);
        assertThat(paymentLineDTO1).isNotEqualTo(paymentLineDTO2);
        paymentLineDTO1.setId(null);
        assertThat(paymentLineDTO1).isNotEqualTo(paymentLineDTO2);
    }
}
