package org.gnsg.v1.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class AuditEventTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));

    public static AuditEvent getAuditEventSample1() {
        return new AuditEvent()
            .id(1L)
            .entityName("entityName1")
            .entityId("entityId1")
            .action("action1")
            .changedBy("changedBy1")
            .ipAddress("ipAddress1")
            .userAgent("userAgent1");
    }

    public static AuditEvent getAuditEventSample2() {
        return new AuditEvent()
            .id(2L)
            .entityName("entityName2")
            .entityId("entityId2")
            .action("action2")
            .changedBy("changedBy2")
            .ipAddress("ipAddress2")
            .userAgent("userAgent2");
    }

    public static AuditEvent getAuditEventRandomSampleGenerator() {
        return new AuditEvent()
            .id(longCount.incrementAndGet())
            .entityName(UUID.randomUUID().toString())
            .entityId(UUID.randomUUID().toString())
            .action(UUID.randomUUID().toString())
            .changedBy(UUID.randomUUID().toString())
            .ipAddress(UUID.randomUUID().toString())
            .userAgent(UUID.randomUUID().toString());
    }
}
