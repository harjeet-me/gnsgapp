package org.gnsg.v1.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class ActivityLogTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));

    public static ActivityLog getActivityLogSample1() {
        return new ActivityLog()
            .id(1L)
            .referenceType("referenceType1")
            .referenceNo("referenceNo1")
            .activityType("activityType1")
            .performedBy("performedBy1");
    }

    public static ActivityLog getActivityLogSample2() {
        return new ActivityLog()
            .id(2L)
            .referenceType("referenceType2")
            .referenceNo("referenceNo2")
            .activityType("activityType2")
            .performedBy("performedBy2");
    }

    public static ActivityLog getActivityLogRandomSampleGenerator() {
        return new ActivityLog()
            .id(longCount.incrementAndGet())
            .referenceType(UUID.randomUUID().toString())
            .referenceNo(UUID.randomUUID().toString())
            .activityType(UUID.randomUUID().toString())
            .performedBy(UUID.randomUUID().toString());
    }
}
