package org.gnsg.v1.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class PaymentBatchTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));
    private static final AtomicInteger intCount = new AtomicInteger(random.nextInt() + (2 * Short.MAX_VALUE));

    public static PaymentBatch getPaymentBatchSample1() {
        return new PaymentBatch()
            .id(1L)
            .batchNo("batchNo1")
            .totalLines(1)
            .totalDuties(1)
            .approvedBy("approvedBy1")
            .paymentMethod("paymentMethod1")
            .createdBy("createdBy1")
            .lastModifiedBy("lastModifiedBy1");
    }

    public static PaymentBatch getPaymentBatchSample2() {
        return new PaymentBatch()
            .id(2L)
            .batchNo("batchNo2")
            .totalLines(2)
            .totalDuties(2)
            .approvedBy("approvedBy2")
            .paymentMethod("paymentMethod2")
            .createdBy("createdBy2")
            .lastModifiedBy("lastModifiedBy2");
    }

    public static PaymentBatch getPaymentBatchRandomSampleGenerator() {
        return new PaymentBatch()
            .id(longCount.incrementAndGet())
            .batchNo(UUID.randomUUID().toString())
            .totalLines(intCount.incrementAndGet())
            .totalDuties(intCount.incrementAndGet())
            .approvedBy(UUID.randomUUID().toString())
            .paymentMethod(UUID.randomUUID().toString())
            .createdBy(UUID.randomUUID().toString())
            .lastModifiedBy(UUID.randomUUID().toString());
    }
}
