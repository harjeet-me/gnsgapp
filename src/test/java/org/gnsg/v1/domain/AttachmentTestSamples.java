package org.gnsg.v1.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class AttachmentTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));

    public static Attachment getAttachmentSample1() {
        return new Attachment()
            .id(1L)
            .fileName("fileName1")
            .fileType("fileType1")
            .fileUrl("fileUrl1")
            .fileSize(1L)
            .referenceType("referenceType1")
            .referenceNo("referenceNo1")
            .uploadedBy("uploadedBy1");
    }

    public static Attachment getAttachmentSample2() {
        return new Attachment()
            .id(2L)
            .fileName("fileName2")
            .fileType("fileType2")
            .fileUrl("fileUrl2")
            .fileSize(2L)
            .referenceType("referenceType2")
            .referenceNo("referenceNo2")
            .uploadedBy("uploadedBy2");
    }

    public static Attachment getAttachmentRandomSampleGenerator() {
        return new Attachment()
            .id(longCount.incrementAndGet())
            .fileName(UUID.randomUUID().toString())
            .fileType(UUID.randomUUID().toString())
            .fileUrl(UUID.randomUUID().toString())
            .fileSize(longCount.incrementAndGet())
            .referenceType(UUID.randomUUID().toString())
            .referenceNo(UUID.randomUUID().toString())
            .uploadedBy(UUID.randomUUID().toString());
    }
}
