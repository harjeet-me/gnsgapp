package org.gnsg.v1.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class AutomationJobLogTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));
    private static final AtomicInteger intCount = new AtomicInteger(random.nextInt() + (2 * Short.MAX_VALUE));

    public static AutomationJobLog getAutomationJobLogSample1() {
        return new AutomationJobLog()
            .id(1L)
            .jobName("jobName1")
            .jobType("jobType1")
            .referenceType("referenceType1")
            .referenceNo("referenceNo1")
            .recordsProcessed(1)
            .successCount(1)
            .failureCount(1)
            .createdBy("createdBy1");
    }

    public static AutomationJobLog getAutomationJobLogSample2() {
        return new AutomationJobLog()
            .id(2L)
            .jobName("jobName2")
            .jobType("jobType2")
            .referenceType("referenceType2")
            .referenceNo("referenceNo2")
            .recordsProcessed(2)
            .successCount(2)
            .failureCount(2)
            .createdBy("createdBy2");
    }

    public static AutomationJobLog getAutomationJobLogRandomSampleGenerator() {
        return new AutomationJobLog()
            .id(longCount.incrementAndGet())
            .jobName(UUID.randomUUID().toString())
            .jobType(UUID.randomUUID().toString())
            .referenceType(UUID.randomUUID().toString())
            .referenceNo(UUID.randomUUID().toString())
            .recordsProcessed(intCount.incrementAndGet())
            .successCount(intCount.incrementAndGet())
            .failureCount(intCount.incrementAndGet())
            .createdBy(UUID.randomUUID().toString());
    }
}
