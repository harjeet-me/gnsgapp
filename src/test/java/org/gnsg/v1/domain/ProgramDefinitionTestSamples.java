package org.gnsg.v1.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class ProgramDefinitionTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));
    private static final AtomicInteger intCount = new AtomicInteger(random.nextInt() + (2 * Short.MAX_VALUE));

    public static ProgramDefinition getProgramDefinitionSample1() {
        return new ProgramDefinition().id(1L).nameEnglish("nameEnglish1").namePunjabi("namePunjabi1").defaultDurationMinutes(1);
    }

    public static ProgramDefinition getProgramDefinitionSample2() {
        return new ProgramDefinition().id(2L).nameEnglish("nameEnglish2").namePunjabi("namePunjabi2").defaultDurationMinutes(2);
    }

    public static ProgramDefinition getProgramDefinitionRandomSampleGenerator() {
        return new ProgramDefinition()
            .id(longCount.incrementAndGet())
            .nameEnglish(UUID.randomUUID().toString())
            .namePunjabi(UUID.randomUUID().toString())
            .defaultDurationMinutes(intCount.incrementAndGet());
    }
}
