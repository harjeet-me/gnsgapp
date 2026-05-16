package org.gnsg.v1.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class RosterDutyTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));

    public static RosterDuty getRosterDutySample1() {
        return new RosterDuty()
            .id(1L)
            .dutyName("dutyName1")
            .locationText("locationText1")
            .declineReason("declineReason1")
            .createdBy("createdBy1")
            .lastModifiedBy("lastModifiedBy1");
    }

    public static RosterDuty getRosterDutySample2() {
        return new RosterDuty()
            .id(2L)
            .dutyName("dutyName2")
            .locationText("locationText2")
            .declineReason("declineReason2")
            .createdBy("createdBy2")
            .lastModifiedBy("lastModifiedBy2");
    }

    public static RosterDuty getRosterDutyRandomSampleGenerator() {
        return new RosterDuty()
            .id(longCount.incrementAndGet())
            .dutyName(UUID.randomUUID().toString())
            .locationText(UUID.randomUUID().toString())
            .declineReason(UUID.randomUUID().toString())
            .createdBy(UUID.randomUUID().toString())
            .lastModifiedBy(UUID.randomUUID().toString());
    }
}
