package org.gnsg.v1.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.gnsg.v1.domain.AnandKarajBookingTestSamples.*;
import static org.gnsg.v1.domain.BookingTestSamples.*;
import static org.gnsg.v1.domain.CalendarEventTestSamples.*;
import static org.gnsg.v1.domain.RosterDutyTestSamples.*;

import org.gnsg.v1.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class CalendarEventTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(CalendarEvent.class);
        CalendarEvent calendarEvent1 = getCalendarEventSample1();
        CalendarEvent calendarEvent2 = new CalendarEvent();
        assertThat(calendarEvent1).isNotEqualTo(calendarEvent2);

        calendarEvent2.setId(calendarEvent1.getId());
        assertThat(calendarEvent1).isEqualTo(calendarEvent2);

        calendarEvent2 = getCalendarEventSample2();
        assertThat(calendarEvent1).isNotEqualTo(calendarEvent2);
    }

    @Test
    void bookingTest() {
        CalendarEvent calendarEvent = getCalendarEventRandomSampleGenerator();
        Booking bookingBack = getBookingRandomSampleGenerator();

        calendarEvent.setBooking(bookingBack);
        assertThat(calendarEvent.getBooking()).isEqualTo(bookingBack);

        calendarEvent.booking(null);
        assertThat(calendarEvent.getBooking()).isNull();
    }

    @Test
    void anandKarajBookingTest() {
        CalendarEvent calendarEvent = getCalendarEventRandomSampleGenerator();
        AnandKarajBooking anandKarajBookingBack = getAnandKarajBookingRandomSampleGenerator();

        calendarEvent.setAnandKarajBooking(anandKarajBookingBack);
        assertThat(calendarEvent.getAnandKarajBooking()).isEqualTo(anandKarajBookingBack);

        calendarEvent.anandKarajBooking(null);
        assertThat(calendarEvent.getAnandKarajBooking()).isNull();
    }

    @Test
    void rosterDutyTest() {
        CalendarEvent calendarEvent = getCalendarEventRandomSampleGenerator();
        RosterDuty rosterDutyBack = getRosterDutyRandomSampleGenerator();

        calendarEvent.setRosterDuty(rosterDutyBack);
        assertThat(calendarEvent.getRosterDuty()).isEqualTo(rosterDutyBack);

        calendarEvent.rosterDuty(null);
        assertThat(calendarEvent.getRosterDuty()).isNull();
    }
}
