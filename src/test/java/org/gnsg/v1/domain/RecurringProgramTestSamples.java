package org.gnsg.v1.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class RecurringProgramTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));

    public static RecurringProgram getRecurringProgramSample1() {
        return new RecurringProgram()
            .id(1L)
            .name("name1")
            .startTime("startTime1")
            .endTime("endTime1")
            .locationText("locationText1")
            .createdBy("createdBy1");
    }

    public static RecurringProgram getRecurringProgramSample2() {
        return new RecurringProgram()
            .id(2L)
            .name("name2")
            .startTime("startTime2")
            .endTime("endTime2")
            .locationText("locationText2")
            .createdBy("createdBy2");
    }

    public static RecurringProgram getRecurringProgramRandomSampleGenerator() {
        return new RecurringProgram()
            .id(longCount.incrementAndGet())
            .name(UUID.randomUUID().toString())
            .startTime(UUID.randomUUID().toString())
            .endTime(UUID.randomUUID().toString())
            .locationText(UUID.randomUUID().toString())
            .createdBy(UUID.randomUUID().toString());
    }
}
