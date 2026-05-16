package org.gnsg.v1.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class CalendarEventTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));
    private static final AtomicInteger intCount = new AtomicInteger(random.nextInt() + (2 * Short.MAX_VALUE));

    public static CalendarEvent getCalendarEventSample1() {
        return new CalendarEvent()
            .id(1L)
            .referenceType("referenceType1")
            .referenceNo("referenceNo1")
            .title("title1")
            .locationText("locationText1")
            .status("status1")
            .colorCode("colorCode1")
            .displayOrder(1);
    }

    public static CalendarEvent getCalendarEventSample2() {
        return new CalendarEvent()
            .id(2L)
            .referenceType("referenceType2")
            .referenceNo("referenceNo2")
            .title("title2")
            .locationText("locationText2")
            .status("status2")
            .colorCode("colorCode2")
            .displayOrder(2);
    }

    public static CalendarEvent getCalendarEventRandomSampleGenerator() {
        return new CalendarEvent()
            .id(longCount.incrementAndGet())
            .referenceType(UUID.randomUUID().toString())
            .referenceNo(UUID.randomUUID().toString())
            .title(UUID.randomUUID().toString())
            .locationText(UUID.randomUUID().toString())
            .status(UUID.randomUUID().toString())
            .colorCode(UUID.randomUUID().toString())
            .displayOrder(intCount.incrementAndGet());
    }
}
