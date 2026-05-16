package org.gnsg.v1.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class AnandKarajBookingTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));
    private static final AtomicInteger intCount = new AtomicInteger(random.nextInt() + (2 * Short.MAX_VALUE));

    public static AnandKarajBooking getAnandKarajBookingSample1() {
        return new AnandKarajBooking()
            .id(1L)
            .referenceNo("referenceNo1")
            .externalRefNo("externalRefNo1")
            .title("title1")
            .durationMinutes(1)
            .contactPerson("contactPerson1")
            .phone("phone1")
            .email("email1")
            .locationText("locationText1")
            .groomName("groomName1")
            .groomFatherName("groomFatherName1")
            .groomMotherName("groomMotherName1")
            .brideName("brideName1")
            .brideFatherName("brideFatherName1")
            .brideMotherName("brideMotherName1")
            .paymentStatus("paymentStatus1")
            .receiptNo("receiptNo1")
            .sourceChannel("sourceChannel1")
            .createdBy("createdBy1")
            .lastModifiedBy("lastModifiedBy1");
    }

    public static AnandKarajBooking getAnandKarajBookingSample2() {
        return new AnandKarajBooking()
            .id(2L)
            .referenceNo("referenceNo2")
            .externalRefNo("externalRefNo2")
            .title("title2")
            .durationMinutes(2)
            .contactPerson("contactPerson2")
            .phone("phone2")
            .email("email2")
            .locationText("locationText2")
            .groomName("groomName2")
            .groomFatherName("groomFatherName2")
            .groomMotherName("groomMotherName2")
            .brideName("brideName2")
            .brideFatherName("brideFatherName2")
            .brideMotherName("brideMotherName2")
            .paymentStatus("paymentStatus2")
            .receiptNo("receiptNo2")
            .sourceChannel("sourceChannel2")
            .createdBy("createdBy2")
            .lastModifiedBy("lastModifiedBy2");
    }

    public static AnandKarajBooking getAnandKarajBookingRandomSampleGenerator() {
        return new AnandKarajBooking()
            .id(longCount.incrementAndGet())
            .referenceNo(UUID.randomUUID().toString())
            .externalRefNo(UUID.randomUUID().toString())
            .title(UUID.randomUUID().toString())
            .durationMinutes(intCount.incrementAndGet())
            .contactPerson(UUID.randomUUID().toString())
            .phone(UUID.randomUUID().toString())
            .email(UUID.randomUUID().toString())
            .locationText(UUID.randomUUID().toString())
            .groomName(UUID.randomUUID().toString())
            .groomFatherName(UUID.randomUUID().toString())
            .groomMotherName(UUID.randomUUID().toString())
            .brideName(UUID.randomUUID().toString())
            .brideFatherName(UUID.randomUUID().toString())
            .brideMotherName(UUID.randomUUID().toString())
            .paymentStatus(UUID.randomUUID().toString())
            .receiptNo(UUID.randomUUID().toString())
            .sourceChannel(UUID.randomUUID().toString())
            .createdBy(UUID.randomUUID().toString())
            .lastModifiedBy(UUID.randomUUID().toString());
    }
}
