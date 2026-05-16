package org.gnsg.v1.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class BookingTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));
    private static final AtomicInteger intCount = new AtomicInteger(random.nextInt() + (2 * Short.MAX_VALUE));

    public static Booking getBookingSample1() {
        return new Booking()
            .id(1L)
            .referenceNo("referenceNo1")
            .externalRefNo("externalRefNo1")
            .title("title1")
            .requesterName("requesterName1")
            .contactPerson("contactPerson1")
            .phone("phone1")
            .email("email1")
            .durationMinutes(1)
            .locationText("locationText1")
            .paymentStatus("paymentStatus1")
            .receiptNo("receiptNo1")
            .sourceChannel("sourceChannel1")
            .createdBy("createdBy1")
            .lastModifiedBy("lastModifiedBy1");
    }

    public static Booking getBookingSample2() {
        return new Booking()
            .id(2L)
            .referenceNo("referenceNo2")
            .externalRefNo("externalRefNo2")
            .title("title2")
            .requesterName("requesterName2")
            .contactPerson("contactPerson2")
            .phone("phone2")
            .email("email2")
            .durationMinutes(2)
            .locationText("locationText2")
            .paymentStatus("paymentStatus2")
            .receiptNo("receiptNo2")
            .sourceChannel("sourceChannel2")
            .createdBy("createdBy2")
            .lastModifiedBy("lastModifiedBy2");
    }

    public static Booking getBookingRandomSampleGenerator() {
        return new Booking()
            .id(longCount.incrementAndGet())
            .referenceNo(UUID.randomUUID().toString())
            .externalRefNo(UUID.randomUUID().toString())
            .title(UUID.randomUUID().toString())
            .requesterName(UUID.randomUUID().toString())
            .contactPerson(UUID.randomUUID().toString())
            .phone(UUID.randomUUID().toString())
            .email(UUID.randomUUID().toString())
            .durationMinutes(intCount.incrementAndGet())
            .locationText(UUID.randomUUID().toString())
            .paymentStatus(UUID.randomUUID().toString())
            .receiptNo(UUID.randomUUID().toString())
            .sourceChannel(UUID.randomUUID().toString())
            .createdBy(UUID.randomUUID().toString())
            .lastModifiedBy(UUID.randomUUID().toString());
    }
}
