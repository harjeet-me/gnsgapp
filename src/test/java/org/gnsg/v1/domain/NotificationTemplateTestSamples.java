package org.gnsg.v1.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class NotificationTemplateTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));

    public static NotificationTemplate getNotificationTemplateSample1() {
        return new NotificationTemplate()
            .id(1L)
            .templateCode("templateCode1")
            .templateName("templateName1")
            .channel("channel1")
            .subjectTemplate("subjectTemplate1")
            .language("language1")
            .createdBy("createdBy1");
    }

    public static NotificationTemplate getNotificationTemplateSample2() {
        return new NotificationTemplate()
            .id(2L)
            .templateCode("templateCode2")
            .templateName("templateName2")
            .channel("channel2")
            .subjectTemplate("subjectTemplate2")
            .language("language2")
            .createdBy("createdBy2");
    }

    public static NotificationTemplate getNotificationTemplateRandomSampleGenerator() {
        return new NotificationTemplate()
            .id(longCount.incrementAndGet())
            .templateCode(UUID.randomUUID().toString())
            .templateName(UUID.randomUUID().toString())
            .channel(UUID.randomUUID().toString())
            .subjectTemplate(UUID.randomUUID().toString())
            .language(UUID.randomUUID().toString())
            .createdBy(UUID.randomUUID().toString());
    }
}
