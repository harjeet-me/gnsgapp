package org.gnsg.v1.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.gnsg.v1.domain.AnandKarajBookingTestSamples.*;
import static org.gnsg.v1.domain.BookingTestSamples.*;
import static org.gnsg.v1.domain.GranthiSinghTestSamples.*;
import static org.gnsg.v1.domain.RosterDutyTestSamples.*;

import org.gnsg.v1.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class RosterDutyTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(RosterDuty.class);
        RosterDuty rosterDuty1 = getRosterDutySample1();
        RosterDuty rosterDuty2 = new RosterDuty();
        assertThat(rosterDuty1).isNotEqualTo(rosterDuty2);

        rosterDuty2.setId(rosterDuty1.getId());
        assertThat(rosterDuty1).isEqualTo(rosterDuty2);

        rosterDuty2 = getRosterDutySample2();
        assertThat(rosterDuty1).isNotEqualTo(rosterDuty2);
    }

    @Test
    void assignedGranthiTest() {
        RosterDuty rosterDuty = getRosterDutyRandomSampleGenerator();
        GranthiSingh granthiSinghBack = getGranthiSinghRandomSampleGenerator();

        rosterDuty.setAssignedGranthi(granthiSinghBack);
        assertThat(rosterDuty.getAssignedGranthi()).isEqualTo(granthiSinghBack);

        rosterDuty.assignedGranthi(null);
        assertThat(rosterDuty.getAssignedGranthi()).isNull();
    }

    @Test
    void bookingTest() {
        RosterDuty rosterDuty = getRosterDutyRandomSampleGenerator();
        Booking bookingBack = getBookingRandomSampleGenerator();

        rosterDuty.setBooking(bookingBack);
        assertThat(rosterDuty.getBooking()).isEqualTo(bookingBack);

        rosterDuty.booking(null);
        assertThat(rosterDuty.getBooking()).isNull();
    }

    @Test
    void anandKarajBookingTest() {
        RosterDuty rosterDuty = getRosterDutyRandomSampleGenerator();
        AnandKarajBooking anandKarajBookingBack = getAnandKarajBookingRandomSampleGenerator();

        rosterDuty.setAnandKarajBooking(anandKarajBookingBack);
        assertThat(rosterDuty.getAnandKarajBooking()).isEqualTo(anandKarajBookingBack);

        rosterDuty.anandKarajBooking(null);
        assertThat(rosterDuty.getAnandKarajBooking()).isNull();
    }
}
