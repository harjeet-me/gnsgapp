package org.gnsg.v1.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.gnsg.v1.domain.AnandKarajBookingTestSamples.*;
import static org.gnsg.v1.domain.BookingTestSamples.*;
import static org.gnsg.v1.domain.VolunteerDutyTestSamples.*;

import org.gnsg.v1.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class VolunteerDutyTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(VolunteerDuty.class);
        VolunteerDuty volunteerDuty1 = getVolunteerDutySample1();
        VolunteerDuty volunteerDuty2 = new VolunteerDuty();
        assertThat(volunteerDuty1).isNotEqualTo(volunteerDuty2);

        volunteerDuty2.setId(volunteerDuty1.getId());
        assertThat(volunteerDuty1).isEqualTo(volunteerDuty2);

        volunteerDuty2 = getVolunteerDutySample2();
        assertThat(volunteerDuty1).isNotEqualTo(volunteerDuty2);
    }

    @Test
    void bookingTest() {
        VolunteerDuty volunteerDuty = getVolunteerDutyRandomSampleGenerator();
        Booking bookingBack = getBookingRandomSampleGenerator();

        volunteerDuty.setBooking(bookingBack);
        assertThat(volunteerDuty.getBooking()).isEqualTo(bookingBack);

        volunteerDuty.booking(null);
        assertThat(volunteerDuty.getBooking()).isNull();
    }

    @Test
    void anandKarajBookingTest() {
        VolunteerDuty volunteerDuty = getVolunteerDutyRandomSampleGenerator();
        AnandKarajBooking anandKarajBookingBack = getAnandKarajBookingRandomSampleGenerator();

        volunteerDuty.setAnandKarajBooking(anandKarajBookingBack);
        assertThat(volunteerDuty.getAnandKarajBooking()).isEqualTo(anandKarajBookingBack);

        volunteerDuty.anandKarajBooking(null);
        assertThat(volunteerDuty.getAnandKarajBooking()).isNull();
    }
}
