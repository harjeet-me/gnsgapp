package org.gnsg.v1.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.gnsg.v1.domain.GranthiPortalPreferenceTestSamples.*;
import static org.gnsg.v1.domain.GranthiSinghTestSamples.*;

import org.gnsg.v1.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class GranthiPortalPreferenceTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(GranthiPortalPreference.class);
        GranthiPortalPreference granthiPortalPreference1 = getGranthiPortalPreferenceSample1();
        GranthiPortalPreference granthiPortalPreference2 = new GranthiPortalPreference();
        assertThat(granthiPortalPreference1).isNotEqualTo(granthiPortalPreference2);

        granthiPortalPreference2.setId(granthiPortalPreference1.getId());
        assertThat(granthiPortalPreference1).isEqualTo(granthiPortalPreference2);

        granthiPortalPreference2 = getGranthiPortalPreferenceSample2();
        assertThat(granthiPortalPreference1).isNotEqualTo(granthiPortalPreference2);
    }

    @Test
    void granthiTest() {
        GranthiPortalPreference granthiPortalPreference = getGranthiPortalPreferenceRandomSampleGenerator();
        GranthiSingh granthiSinghBack = getGranthiSinghRandomSampleGenerator();

        granthiPortalPreference.setGranthi(granthiSinghBack);
        assertThat(granthiPortalPreference.getGranthi()).isEqualTo(granthiSinghBack);

        granthiPortalPreference.granthi(null);
        assertThat(granthiPortalPreference.getGranthi()).isNull();
    }
}
