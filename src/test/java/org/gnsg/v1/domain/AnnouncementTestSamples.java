package org.gnsg.v1.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class AnnouncementTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));

    public static Announcement getAnnouncementSample1() {
        return new Announcement()
            .id(1L)
            .title("title1")
            .language("language1")
            .channel("channel1")
            .referenceType("referenceType1")
            .referenceNo("referenceNo1")
            .createdBy("createdBy1");
    }

    public static Announcement getAnnouncementSample2() {
        return new Announcement()
            .id(2L)
            .title("title2")
            .language("language2")
            .channel("channel2")
            .referenceType("referenceType2")
            .referenceNo("referenceNo2")
            .createdBy("createdBy2");
    }

    public static Announcement getAnnouncementRandomSampleGenerator() {
        return new Announcement()
            .id(longCount.incrementAndGet())
            .title(UUID.randomUUID().toString())
            .language(UUID.randomUUID().toString())
            .channel(UUID.randomUUID().toString())
            .referenceType(UUID.randomUUID().toString())
            .referenceNo(UUID.randomUUID().toString())
            .createdBy(UUID.randomUUID().toString());
    }
}
