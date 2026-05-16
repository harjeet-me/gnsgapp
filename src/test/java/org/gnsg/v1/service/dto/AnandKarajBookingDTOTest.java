package org.gnsg.v1.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import org.gnsg.v1.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class AnandKarajBookingDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(AnandKarajBookingDTO.class);
        AnandKarajBookingDTO anandKarajBookingDTO1 = new AnandKarajBookingDTO();
        anandKarajBookingDTO1.setId(1L);
        AnandKarajBookingDTO anandKarajBookingDTO2 = new AnandKarajBookingDTO();
        assertThat(anandKarajBookingDTO1).isNotEqualTo(anandKarajBookingDTO2);
        anandKarajBookingDTO2.setId(anandKarajBookingDTO1.getId());
        assertThat(anandKarajBookingDTO1).isEqualTo(anandKarajBookingDTO2);
        anandKarajBookingDTO2.setId(2L);
        assertThat(anandKarajBookingDTO1).isNotEqualTo(anandKarajBookingDTO2);
        anandKarajBookingDTO1.setId(null);
        assertThat(anandKarajBookingDTO1).isNotEqualTo(anandKarajBookingDTO2);
    }
}
