package org.gnsg.v1.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import org.gnsg.v1.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class PalkiDispatchDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(PalkiDispatchDTO.class);
        PalkiDispatchDTO palkiDispatchDTO1 = new PalkiDispatchDTO();
        palkiDispatchDTO1.setId(1L);
        PalkiDispatchDTO palkiDispatchDTO2 = new PalkiDispatchDTO();
        assertThat(palkiDispatchDTO1).isNotEqualTo(palkiDispatchDTO2);
        palkiDispatchDTO2.setId(palkiDispatchDTO1.getId());
        assertThat(palkiDispatchDTO1).isEqualTo(palkiDispatchDTO2);
        palkiDispatchDTO2.setId(2L);
        assertThat(palkiDispatchDTO1).isNotEqualTo(palkiDispatchDTO2);
        palkiDispatchDTO1.setId(null);
        assertThat(palkiDispatchDTO1).isNotEqualTo(palkiDispatchDTO2);
    }
}
