package org.gnsg.v1.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class DonationReceiptTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));

    public static DonationReceipt getDonationReceiptSample1() {
        return new DonationReceipt()
            .id(1L)
            .receiptNo("receiptNo1")
            .donorName("donorName1")
            .donorPhone("donorPhone1")
            .donorEmail("donorEmail1")
            .donationCategory("donationCategory1")
            .paymentMethod("paymentMethod1")
            .referenceType("referenceType1")
            .referenceNo("referenceNo1")
            .issuedBy("issuedBy1")
            .createdBy("createdBy1");
    }

    public static DonationReceipt getDonationReceiptSample2() {
        return new DonationReceipt()
            .id(2L)
            .receiptNo("receiptNo2")
            .donorName("donorName2")
            .donorPhone("donorPhone2")
            .donorEmail("donorEmail2")
            .donationCategory("donationCategory2")
            .paymentMethod("paymentMethod2")
            .referenceType("referenceType2")
            .referenceNo("referenceNo2")
            .issuedBy("issuedBy2")
            .createdBy("createdBy2");
    }

    public static DonationReceipt getDonationReceiptRandomSampleGenerator() {
        return new DonationReceipt()
            .id(longCount.incrementAndGet())
            .receiptNo(UUID.randomUUID().toString())
            .donorName(UUID.randomUUID().toString())
            .donorPhone(UUID.randomUUID().toString())
            .donorEmail(UUID.randomUUID().toString())
            .donationCategory(UUID.randomUUID().toString())
            .paymentMethod(UUID.randomUUID().toString())
            .referenceType(UUID.randomUUID().toString())
            .referenceNo(UUID.randomUUID().toString())
            .issuedBy(UUID.randomUUID().toString())
            .createdBy(UUID.randomUUID().toString());
    }
}
