package org.gnsg.v1.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import org.gnsg.v1.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class GranthiSinghDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(GranthiSinghDTO.class);
        GranthiSinghDTO granthiSinghDTO1 = new GranthiSinghDTO();
        granthiSinghDTO1.setId(1L);
        GranthiSinghDTO granthiSinghDTO2 = new GranthiSinghDTO();
        assertThat(granthiSinghDTO1).isNotEqualTo(granthiSinghDTO2);
        granthiSinghDTO2.setId(granthiSinghDTO1.getId());
        assertThat(granthiSinghDTO1).isEqualTo(granthiSinghDTO2);
        granthiSinghDTO2.setId(2L);
        assertThat(granthiSinghDTO1).isNotEqualTo(granthiSinghDTO2);
        granthiSinghDTO1.setId(null);
        assertThat(granthiSinghDTO1).isNotEqualTo(granthiSinghDTO2);
    }
}
