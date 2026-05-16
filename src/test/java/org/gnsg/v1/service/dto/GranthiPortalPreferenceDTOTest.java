package org.gnsg.v1.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import org.gnsg.v1.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class GranthiPortalPreferenceDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(GranthiPortalPreferenceDTO.class);
        GranthiPortalPreferenceDTO granthiPortalPreferenceDTO1 = new GranthiPortalPreferenceDTO();
        granthiPortalPreferenceDTO1.setId(1L);
        GranthiPortalPreferenceDTO granthiPortalPreferenceDTO2 = new GranthiPortalPreferenceDTO();
        assertThat(granthiPortalPreferenceDTO1).isNotEqualTo(granthiPortalPreferenceDTO2);
        granthiPortalPreferenceDTO2.setId(granthiPortalPreferenceDTO1.getId());
        assertThat(granthiPortalPreferenceDTO1).isEqualTo(granthiPortalPreferenceDTO2);
        granthiPortalPreferenceDTO2.setId(2L);
        assertThat(granthiPortalPreferenceDTO1).isNotEqualTo(granthiPortalPreferenceDTO2);
        granthiPortalPreferenceDTO1.setId(null);
        assertThat(granthiPortalPreferenceDTO1).isNotEqualTo(granthiPortalPreferenceDTO2);
    }
}
