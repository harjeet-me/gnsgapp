package org.gnsg.v1.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class MessageLogTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));

    public static MessageLog getMessageLogSample1() {
        return new MessageLog()
            .id(1L)
            .referenceType("referenceType1")
            .referenceNo("referenceNo1")
            .channel("channel1")
            .recipientName("recipientName1")
            .recipientAddress("recipientAddress1")
            .subject("subject1")
            .status("status1")
            .createdBy("createdBy1");
    }

    public static MessageLog getMessageLogSample2() {
        return new MessageLog()
            .id(2L)
            .referenceType("referenceType2")
            .referenceNo("referenceNo2")
            .channel("channel2")
            .recipientName("recipientName2")
            .recipientAddress("recipientAddress2")
            .subject("subject2")
            .status("status2")
            .createdBy("createdBy2");
    }

    public static MessageLog getMessageLogRandomSampleGenerator() {
        return new MessageLog()
            .id(longCount.incrementAndGet())
            .referenceType(UUID.randomUUID().toString())
            .referenceNo(UUID.randomUUID().toString())
            .channel(UUID.randomUUID().toString())
            .recipientName(UUID.randomUUID().toString())
            .recipientAddress(UUID.randomUUID().toString())
            .subject(UUID.randomUUID().toString())
            .status(UUID.randomUUID().toString())
            .createdBy(UUID.randomUUID().toString());
    }
}
