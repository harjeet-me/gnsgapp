package org.gnsg.v1.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class GranthiPortalPreferenceTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));

    public static GranthiPortalPreference getGranthiPortalPreferenceSample1() {
        return new GranthiPortalPreference().id(1L).loginEmail("loginEmail1");
    }

    public static GranthiPortalPreference getGranthiPortalPreferenceSample2() {
        return new GranthiPortalPreference().id(2L).loginEmail("loginEmail2");
    }

    public static GranthiPortalPreference getGranthiPortalPreferenceRandomSampleGenerator() {
        return new GranthiPortalPreference().id(longCount.incrementAndGet()).loginEmail(UUID.randomUUID().toString());
    }
}
