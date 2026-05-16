package org.gnsg.v1.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class CalendarViewSettingTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));
    private static final AtomicInteger intCount = new AtomicInteger(random.nextInt() + (2 * Short.MAX_VALUE));

    public static CalendarViewSetting getCalendarViewSettingSample1() {
        return new CalendarViewSetting()
            .id(1L)
            .viewName("viewName1")
            .defaultStartHour(1)
            .defaultEndHour(1)
            .slotDurationMinutes(1)
            .colorProgramBooking("colorProgramBooking1")
            .colorAnandKaraj("colorAnandKaraj1")
            .colorRosterDuty("colorRosterDuty1")
            .colorVolunteerDuty("colorVolunteerDuty1")
            .colorPalkiDispatch("colorPalkiDispatch1")
            .createdBy("createdBy1");
    }

    public static CalendarViewSetting getCalendarViewSettingSample2() {
        return new CalendarViewSetting()
            .id(2L)
            .viewName("viewName2")
            .defaultStartHour(2)
            .defaultEndHour(2)
            .slotDurationMinutes(2)
            .colorProgramBooking("colorProgramBooking2")
            .colorAnandKaraj("colorAnandKaraj2")
            .colorRosterDuty("colorRosterDuty2")
            .colorVolunteerDuty("colorVolunteerDuty2")
            .colorPalkiDispatch("colorPalkiDispatch2")
            .createdBy("createdBy2");
    }

    public static CalendarViewSetting getCalendarViewSettingRandomSampleGenerator() {
        return new CalendarViewSetting()
            .id(longCount.incrementAndGet())
            .viewName(UUID.randomUUID().toString())
            .defaultStartHour(intCount.incrementAndGet())
            .defaultEndHour(intCount.incrementAndGet())
            .slotDurationMinutes(intCount.incrementAndGet())
            .colorProgramBooking(UUID.randomUUID().toString())
            .colorAnandKaraj(UUID.randomUUID().toString())
            .colorRosterDuty(UUID.randomUUID().toString())
            .colorVolunteerDuty(UUID.randomUUID().toString())
            .colorPalkiDispatch(UUID.randomUUID().toString())
            .createdBy(UUID.randomUUID().toString());
    }
}
