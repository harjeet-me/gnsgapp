package org.gnsg.v1.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.gnsg.v1.domain.AnandKarajBookingTestSamples.*;
import static org.gnsg.v1.domain.GranthiSinghTestSamples.*;
import static org.gnsg.v1.domain.LocationTestSamples.*;

import org.gnsg.v1.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class AnandKarajBookingTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(AnandKarajBooking.class);
        AnandKarajBooking anandKarajBooking1 = getAnandKarajBookingSample1();
        AnandKarajBooking anandKarajBooking2 = new AnandKarajBooking();
        assertThat(anandKarajBooking1).isNotEqualTo(anandKarajBooking2);

        anandKarajBooking2.setId(anandKarajBooking1.getId());
        assertThat(anandKarajBooking1).isEqualTo(anandKarajBooking2);

        anandKarajBooking2 = getAnandKarajBookingSample2();
        assertThat(anandKarajBooking1).isNotEqualTo(anandKarajBooking2);
    }

    @Test
    void locationTest() {
        AnandKarajBooking anandKarajBooking = getAnandKarajBookingRandomSampleGenerator();
        Location locationBack = getLocationRandomSampleGenerator();

        anandKarajBooking.setLocation(locationBack);
        assertThat(anandKarajBooking.getLocation()).isEqualTo(locationBack);

        anandKarajBooking.location(null);
        assertThat(anandKarajBooking.getLocation()).isNull();
    }

    @Test
    void assignedGranthiTest() {
        AnandKarajBooking anandKarajBooking = getAnandKarajBookingRandomSampleGenerator();
        GranthiSingh granthiSinghBack = getGranthiSinghRandomSampleGenerator();

        anandKarajBooking.setAssignedGranthi(granthiSinghBack);
        assertThat(anandKarajBooking.getAssignedGranthi()).isEqualTo(granthiSinghBack);

        anandKarajBooking.assignedGranthi(null);
        assertThat(anandKarajBooking.getAssignedGranthi()).isNull();
    }
}
