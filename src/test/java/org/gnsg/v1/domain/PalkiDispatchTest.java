package org.gnsg.v1.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.gnsg.v1.domain.BookingTestSamples.*;
import static org.gnsg.v1.domain.PalkiDispatchTestSamples.*;

import org.gnsg.v1.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class PalkiDispatchTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(PalkiDispatch.class);
        PalkiDispatch palkiDispatch1 = getPalkiDispatchSample1();
        PalkiDispatch palkiDispatch2 = new PalkiDispatch();
        assertThat(palkiDispatch1).isNotEqualTo(palkiDispatch2);

        palkiDispatch2.setId(palkiDispatch1.getId());
        assertThat(palkiDispatch1).isEqualTo(palkiDispatch2);

        palkiDispatch2 = getPalkiDispatchSample2();
        assertThat(palkiDispatch1).isNotEqualTo(palkiDispatch2);
    }

    @Test
    void bookingTest() {
        PalkiDispatch palkiDispatch = getPalkiDispatchRandomSampleGenerator();
        Booking bookingBack = getBookingRandomSampleGenerator();

        palkiDispatch.setBooking(bookingBack);
        assertThat(palkiDispatch.getBooking()).isEqualTo(bookingBack);

        palkiDispatch.booking(null);
        assertThat(palkiDispatch.getBooking()).isNull();
    }
}
