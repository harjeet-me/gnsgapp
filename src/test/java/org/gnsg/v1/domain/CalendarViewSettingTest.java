package org.gnsg.v1.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.gnsg.v1.domain.CalendarViewSettingTestSamples.*;

import org.gnsg.v1.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class CalendarViewSettingTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(CalendarViewSetting.class);
        CalendarViewSetting calendarViewSetting1 = getCalendarViewSettingSample1();
        CalendarViewSetting calendarViewSetting2 = new CalendarViewSetting();
        assertThat(calendarViewSetting1).isNotEqualTo(calendarViewSetting2);

        calendarViewSetting2.setId(calendarViewSetting1.getId());
        assertThat(calendarViewSetting1).isEqualTo(calendarViewSetting2);

        calendarViewSetting2 = getCalendarViewSettingSample2();
        assertThat(calendarViewSetting1).isNotEqualTo(calendarViewSetting2);
    }
}
