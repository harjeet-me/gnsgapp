package org.gnsg.v1.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.gnsg.v1.domain.GranthiSinghTestSamples.*;

import org.gnsg.v1.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class GranthiSinghTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(GranthiSingh.class);
        GranthiSingh granthiSingh1 = getGranthiSinghSample1();
        GranthiSingh granthiSingh2 = new GranthiSingh();
        assertThat(granthiSingh1).isNotEqualTo(granthiSingh2);

        granthiSingh2.setId(granthiSingh1.getId());
        assertThat(granthiSingh1).isEqualTo(granthiSingh2);

        granthiSingh2 = getGranthiSinghSample2();
        assertThat(granthiSingh1).isNotEqualTo(granthiSingh2);
    }
}
