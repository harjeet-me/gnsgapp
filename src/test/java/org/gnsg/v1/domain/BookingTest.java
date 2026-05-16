package org.gnsg.v1.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.gnsg.v1.domain.BookingTestSamples.*;
import static org.gnsg.v1.domain.GranthiSinghTestSamples.*;
import static org.gnsg.v1.domain.LocationTestSamples.*;
import static org.gnsg.v1.domain.ProgramDefinitionTestSamples.*;

import org.gnsg.v1.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class BookingTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Booking.class);
        Booking booking1 = getBookingSample1();
        Booking booking2 = new Booking();
        assertThat(booking1).isNotEqualTo(booking2);

        booking2.setId(booking1.getId());
        assertThat(booking1).isEqualTo(booking2);

        booking2 = getBookingSample2();
        assertThat(booking1).isNotEqualTo(booking2);
    }

    @Test
    void programDefinitionTest() {
        Booking booking = getBookingRandomSampleGenerator();
        ProgramDefinition programDefinitionBack = getProgramDefinitionRandomSampleGenerator();

        booking.setProgramDefinition(programDefinitionBack);
        assertThat(booking.getProgramDefinition()).isEqualTo(programDefinitionBack);

        booking.programDefinition(null);
        assertThat(booking.getProgramDefinition()).isNull();
    }

    @Test
    void locationTest() {
        Booking booking = getBookingRandomSampleGenerator();
        Location locationBack = getLocationRandomSampleGenerator();

        booking.setLocation(locationBack);
        assertThat(booking.getLocation()).isEqualTo(locationBack);

        booking.location(null);
        assertThat(booking.getLocation()).isNull();
    }

    @Test
    void assignedGranthiTest() {
        Booking booking = getBookingRandomSampleGenerator();
        GranthiSingh granthiSinghBack = getGranthiSinghRandomSampleGenerator();

        booking.setAssignedGranthi(granthiSinghBack);
        assertThat(booking.getAssignedGranthi()).isEqualTo(granthiSinghBack);

        booking.assignedGranthi(null);
        assertThat(booking.getAssignedGranthi()).isNull();
    }
}
