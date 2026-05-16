package org.gnsg.v1.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class VolunteerDutyTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));

    public static VolunteerDuty getVolunteerDutySample1() {
        return new VolunteerDuty()
            .id(1L)
            .volunteerName("volunteerName1")
            .phone("phone1")
            .email("email1")
            .dutyName("dutyName1")
            .dutyArea("dutyArea1")
            .createdBy("createdBy1");
    }

    public static VolunteerDuty getVolunteerDutySample2() {
        return new VolunteerDuty()
            .id(2L)
            .volunteerName("volunteerName2")
            .phone("phone2")
            .email("email2")
            .dutyName("dutyName2")
            .dutyArea("dutyArea2")
            .createdBy("createdBy2");
    }

    public static VolunteerDuty getVolunteerDutyRandomSampleGenerator() {
        return new VolunteerDuty()
            .id(longCount.incrementAndGet())
            .volunteerName(UUID.randomUUID().toString())
            .phone(UUID.randomUUID().toString())
            .email(UUID.randomUUID().toString())
            .dutyName(UUID.randomUUID().toString())
            .dutyArea(UUID.randomUUID().toString())
            .createdBy(UUID.randomUUID().toString());
    }
}
