package org.gnsg.v1.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class MediaArchiveTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));

    public static MediaArchive getMediaArchiveSample1() {
        return new MediaArchive()
            .id(1L)
            .title("title1")
            .referenceType("referenceType1")
            .referenceNo("referenceNo1")
            .fileUrl("fileUrl1")
            .thumbnailUrl("thumbnailUrl1")
            .speakerOrJathaName("speakerOrJathaName1")
            .tags("tags1")
            .createdBy("createdBy1");
    }

    public static MediaArchive getMediaArchiveSample2() {
        return new MediaArchive()
            .id(2L)
            .title("title2")
            .referenceType("referenceType2")
            .referenceNo("referenceNo2")
            .fileUrl("fileUrl2")
            .thumbnailUrl("thumbnailUrl2")
            .speakerOrJathaName("speakerOrJathaName2")
            .tags("tags2")
            .createdBy("createdBy2");
    }

    public static MediaArchive getMediaArchiveRandomSampleGenerator() {
        return new MediaArchive()
            .id(longCount.incrementAndGet())
            .title(UUID.randomUUID().toString())
            .referenceType(UUID.randomUUID().toString())
            .referenceNo(UUID.randomUUID().toString())
            .fileUrl(UUID.randomUUID().toString())
            .thumbnailUrl(UUID.randomUUID().toString())
            .speakerOrJathaName(UUID.randomUUID().toString())
            .tags(UUID.randomUUID().toString())
            .createdBy(UUID.randomUUID().toString());
    }
}
