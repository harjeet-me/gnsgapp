package org.gnsg.v1.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class DutyAttendanceTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));

    public static DutyAttendance getDutyAttendanceSample1() {
        return new DutyAttendance().id(1L).markedBy("markedBy1").gpsLocation("gpsLocation1").createdBy("createdBy1");
    }

    public static DutyAttendance getDutyAttendanceSample2() {
        return new DutyAttendance().id(2L).markedBy("markedBy2").gpsLocation("gpsLocation2").createdBy("createdBy2");
    }

    public static DutyAttendance getDutyAttendanceRandomSampleGenerator() {
        return new DutyAttendance()
            .id(longCount.incrementAndGet())
            .markedBy(UUID.randomUUID().toString())
            .gpsLocation(UUID.randomUUID().toString())
            .createdBy(UUID.randomUUID().toString());
    }
}
