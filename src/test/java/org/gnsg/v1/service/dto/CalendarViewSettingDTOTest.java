package org.gnsg.v1.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import org.gnsg.v1.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class CalendarViewSettingDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(CalendarViewSettingDTO.class);
        CalendarViewSettingDTO calendarViewSettingDTO1 = new CalendarViewSettingDTO();
        calendarViewSettingDTO1.setId(1L);
        CalendarViewSettingDTO calendarViewSettingDTO2 = new CalendarViewSettingDTO();
        assertThat(calendarViewSettingDTO1).isNotEqualTo(calendarViewSettingDTO2);
        calendarViewSettingDTO2.setId(calendarViewSettingDTO1.getId());
        assertThat(calendarViewSettingDTO1).isEqualTo(calendarViewSettingDTO2);
        calendarViewSettingDTO2.setId(2L);
        assertThat(calendarViewSettingDTO1).isNotEqualTo(calendarViewSettingDTO2);
        calendarViewSettingDTO1.setId(null);
        assertThat(calendarViewSettingDTO1).isNotEqualTo(calendarViewSettingDTO2);
    }
}
