package org.gnsg.v1.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class ReportSnapshotTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));
    private static final AtomicInteger intCount = new AtomicInteger(random.nextInt() + (2 * Short.MAX_VALUE));

    public static ReportSnapshot getReportSnapshotSample1() {
        return new ReportSnapshot()
            .id(1L)
            .reportName("reportName1")
            .generatedFor("generatedFor1")
            .totalBookings(1)
            .totalDuties(1)
            .totalCompletedDuties(1)
            .totalDeclinedDuties(1)
            .totalAbsentDuties(1)
            .generatedBy("generatedBy1");
    }

    public static ReportSnapshot getReportSnapshotSample2() {
        return new ReportSnapshot()
            .id(2L)
            .reportName("reportName2")
            .generatedFor("generatedFor2")
            .totalBookings(2)
            .totalDuties(2)
            .totalCompletedDuties(2)
            .totalDeclinedDuties(2)
            .totalAbsentDuties(2)
            .generatedBy("generatedBy2");
    }

    public static ReportSnapshot getReportSnapshotRandomSampleGenerator() {
        return new ReportSnapshot()
            .id(longCount.incrementAndGet())
            .reportName(UUID.randomUUID().toString())
            .generatedFor(UUID.randomUUID().toString())
            .totalBookings(intCount.incrementAndGet())
            .totalDuties(intCount.incrementAndGet())
            .totalCompletedDuties(intCount.incrementAndGet())
            .totalDeclinedDuties(intCount.incrementAndGet())
            .totalAbsentDuties(intCount.incrementAndGet())
            .generatedBy(UUID.randomUUID().toString());
    }
}
