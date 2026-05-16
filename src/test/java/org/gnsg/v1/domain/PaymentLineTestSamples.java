package org.gnsg.v1.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class PaymentLineTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));

    public static PaymentLine getPaymentLineSample1() {
        return new PaymentLine().id(1L).description("description1");
    }

    public static PaymentLine getPaymentLineSample2() {
        return new PaymentLine().id(2L).description("description2");
    }

    public static PaymentLine getPaymentLineRandomSampleGenerator() {
        return new PaymentLine().id(longCount.incrementAndGet()).description(UUID.randomUUID().toString());
    }
}
